package reservaavion;

public class PasajeroGeneral extends Pasajero {
    public PasajeroGeneral(String nombre, String identificacion, String nacionalidad) {
        super(nombre, identificacion, nacionalidad);
    }

    @Override
    public String getTipoPasajero() {
        return "GENERAL";
    }
}
