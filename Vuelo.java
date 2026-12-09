package reservaavion;

public class Vuelo {
    public enum Estado {
        PROGRAMADO, EN_VUELO, ATERRIZADO, CANCELADO
    }

    private String origen;
    private String destino;
    private String horaSalida;
    private String horaLlegada;
    private Estado estado = Estado.PROGRAMADO;

    public Vuelo(String origen, String destino, String horaSalida, String horaLlegada) {
        this.origen = origen;
        this.destino = destino;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
    }

    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }
    public String getHoraSalida() { return horaSalida; }
    public String getHoraLlegada() { return horaLlegada; }
    public Estado getEstado() { return estado; }

    public void actualizarDatos(String origen, String destino,
                                String horaSalida, String horaLlegada) {
        if (estado != Estado.PROGRAMADO) {
            throw new IllegalStateException(
                    "Solo se pueden modificar los datos de un vuelo programado.");
        }
        if (origen.isBlank() || destino.isBlank()
                || horaSalida.isBlank() || horaLlegada.isBlank()) {
            throw new IllegalArgumentException("Todos los datos del vuelo son obligatorios.");
        }
        this.origen = origen;
        this.destino = destino;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
    }

    public void despegarVuelo() {
        if (estado != Estado.PROGRAMADO) {
            throw new IllegalStateException("Solo puede despegar un vuelo programado.");
        }
        estado = Estado.EN_VUELO;
    }

    public void aterrizarVuelo() {
        if (estado != Estado.EN_VUELO) {
            throw new IllegalStateException("El vuelo debe estar en el aire para aterrizar.");
        }
        estado = Estado.ATERRIZADO;
    }

    public void cancelarVuelo() {
        if (estado != Estado.PROGRAMADO) {
            throw new IllegalStateException(
                    "Solo se puede cancelar un vuelo que todavía esté programado.");
        }
        estado = Estado.CANCELADO;
    }
}
