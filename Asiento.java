
package reservaavion;

public class Asiento {

    private final int numero;
    private final String categoria;
    private final String cojineria;
    private final boolean centroEntretenimiento;
    private final boolean reclinable;

    private Pasajero pasajero;
    private boolean reservaFija;

    public Asiento(int numero) {

        this.numero = numero;

        if (numero >= 1 && numero <= 3) {

            this.categoria = "VIP";
            this.cojineria = "Cuero";
            this.centroEntretenimiento = true;
            this.reclinable = true;

        } else {

            this.categoria = "GENERAL";
            this.cojineria = "Cuero";
            this.centroEntretenimiento = false;
            this.reclinable = false;
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getCojineria() {
        return cojineria;
    }

    public boolean tieneCentroEntretenimiento() {
        return centroEntretenimiento;
    }

    public boolean esReclinable() {
        return reclinable;
    }

    public String getDescripcionComodidades() {

        String entretenimiento =
                centroEntretenimiento ? "Sí" : "No";

        String tipoSilla =
                reclinable ? "Reclinable" : "Fija";

        return "Cojinería: " + cojineria
                + " | Centro de entretenimiento: " + entretenimiento
                + " | Silla: " + tipoSilla;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public boolean estaOcupado() {
        return pasajero != null;
    }

    public boolean esReservaFija() {
        return reservaFija;
    }

    public void ocupar(Pasajero pasajero, boolean fija) {

        this.pasajero = pasajero;
        this.reservaFija = fija;
    }

    public void liberar() {

        if (!reservaFija) {
            pasajero = null;
        }
    }
}
