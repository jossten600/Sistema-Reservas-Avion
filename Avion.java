package reservaavion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Avion {
    private final List<Asiento> asientos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private int consecutivo = 1;

    public Avion() {
        for (int i = 1; i <= 10; i++) {
            asientos.add(new Asiento(i));
        }

        // El asiento 1 queda reservado permanentemente para Antonio Hernández.
        Asiento asientoUno = obtenerAsiento(1);
        Pasajero antonio = new PasajeroVIP(
                "Antonio Hernández", "FIJO-001", "Argentina");
        asientoUno.ocupar(antonio, true);
        reservas.add(new Reserva("FIJA-001", antonio, asientoUno));
    }

    public Asiento obtenerAsiento(int numero) {
        if (numero < 1 || numero > 10) return null;
        return asientos.get(numero - 1);
    }

    public List<Asiento> getAsientos() {
        return Collections.unmodifiableList(asientos);
    }

    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }

    public int contarOcupados() {
        int total = 0;
        for (Asiento asiento : asientos) {
            if (asiento.estaOcupado()) total++;
        }
        return total;
    }

    public Reserva reservarAsiento(int numero, Pasajero pasajero) {
        Asiento asiento = obtenerAsiento(numero);

        if (asiento == null) {
            throw new IllegalArgumentException("El número de asiento no existe.");
        }
        if (asiento.estaOcupado()) {
            throw new IllegalStateException("Ese asiento ya está ocupado.");
        }
        if (contarOcupados() >= 10) {
            throw new IllegalStateException("El avión está lleno. No se pueden realizar más reservas.");
        }

        asiento.ocupar(pasajero, false);
        Reserva reserva = new Reserva(
                String.format("RES-%03d", consecutivo++), pasajero, asiento);
        reservas.add(reserva);
        return reserva;
    }

    public void cancelarReserva(int numero) {
        Asiento asiento = obtenerAsiento(numero);

        if (asiento == null) {
            throw new IllegalArgumentException("El número de asiento no existe.");
        }
        if (!asiento.estaOcupado()) {
            throw new IllegalStateException("Ese asiento no tiene una reserva.");
        }
        if (asiento.esReservaFija()) {
            throw new IllegalStateException(
                    "La reserva fija de Antonio Hernández (asiento 1) no se puede cancelar.");
        }

        reservas.removeIf(r -> r.getAsiento().getNumero() == numero);
        asiento.liberar();
    }
}
