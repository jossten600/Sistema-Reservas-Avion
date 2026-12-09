package reservaavion;

public abstract class Pasajero {
    private final String nombre;
    private final String identificacion;
    private final String nacionalidad;

    public Pasajero(String nombre, String identificacion, String nacionalidad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.nacionalidad = nacionalidad;
    }

    public String getNombre() { return nombre; }
    public String getIdentificacion() { return identificacion; }
    public String getNacionalidad() { return nacionalidad; }
    public abstract String getTipoPasajero();

    @Override
    public String toString() {
        return nombre + " (" + getTipoPasajero() + ")";
    }
}
