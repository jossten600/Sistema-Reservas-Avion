package reservaavion;

public class PasajeroVIP extends Pasajero {
    public PasajeroVIP(String nombre, String identificacion, String nacionalidad) {
        super(nombre, identificacion, nacionalidad);
    }

    @Override
    public String getTipoPasajero() {
        return "VIP";
    }
}
