import java.util.Date;

public class SolicitudInscripcion {
    private Estudiante estudiante;
    private Materia materia;
    private Date fechaSolicitud;
    private String estado; // 

    public SolicitudInscripcion(Estudiante estudiante, Materia materia) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = new Date(); 
        this.estado = "Pendiente";
    }

    public Estudiante getEstudiante() { return estudiante; }
    public Materia getMateria() { return materia; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Solicitud: " + estudiante.getApellido() + " -> " + materia.getNombreMateria() + 
               " [" + estado + "]";
    }
}