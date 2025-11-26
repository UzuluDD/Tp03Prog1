public class Tarea {
    private String descripcion;
    private Materia materia;
    private String fechaLimite; 
    private String prioridad; 

    public Tarea(String descripcion, Materia materia, String fechaLimite, String prioridad) {
        this.descripcion = descripcion;
        this.materia = materia;
        this.fechaLimite = fechaLimite;
        this.prioridad = prioridad;
    }

    public String getDescripcion() { return descripcion; }
    public Materia getMateria() { return materia; }
    public String getFechaLimite() { return fechaLimite; }
    public String getPrioridad() { return prioridad; }

    @Override
    public String toString() {
        return "Tarea: " + descripcion + " (" + materia.getNombreMateria() + ") - Para: " + fechaLimite + " [" + prioridad + "]";
    }
}