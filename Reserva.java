package reservaavion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Reserva {
    private final String codigo;
    private final Pasajero pasajero;
    private final Asiento asiento;
    private final LocalDateTime fecha;

    public Reserva(String codigo, Pasajero pasajero, Asiento asiento) {
        this.codigo = codigo;
        this.pasajero = pasajero;
        this.asiento = asiento;
        this.fecha = LocalDateTime.now();
    }

    public String getCodigo() { return codigo; }
    public Pasajero getPasajero() { return pasajero; }
    public Asiento getAsiento() { return asiento; }

    @Override
    public String toString() {
        return codigo + " | Asiento " + asiento.getNumero() + " | "
                + pasajero.getNombre() + " | "
                + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
