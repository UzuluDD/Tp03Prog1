public class TurnoConsulta {
    private Estudiante estudiante;
    private String motivo;
    private String horaLlegada;
    private int duracionEstimada;

    public TurnoConsulta(Estudiante estudiante, String motivo, String horaLlegada, int duracionEstimada) {
        this.estudiante = estudiante;
        this.motivo = motivo;
        this.horaLlegada = horaLlegada;
        this.duracionEstimada = duracionEstimada;
    }

    public Estudiante getEstudiante() { return estudiante; }
    public String getMotivo() { return motivo; }
    public String getHoraLlegada() { return horaLlegada; }

    @Override
    public String toString() {
        return "Turno: " + estudiante.getApellido() + " (" + horaLlegada + ") - Motivo: " + motivo;
    }
}