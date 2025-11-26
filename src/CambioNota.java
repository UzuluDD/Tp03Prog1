import java.util.Date;

public class CambioNota {

    private Estudiante estudiante;
    private Materia materia;
    private Float notaAnterior;
    private Float notaNueva;
    private Date fecha;

    public CambioNota(Estudiante estudiante, Materia materia, Float notaAnterior, Float notaNueva) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.notaAnterior = notaAnterior;
        this.notaNueva = notaNueva;
        this.fecha = new Date();
    }


    public Estudiante getEstudiante() { return estudiante; }
    public Materia getMateria() { return materia; }
    public Float getNotaAnterior() { return notaAnterior; }
    public Float getNotaNueva() { return notaNueva; }
    public Date getFecha() { return fecha; }

    @Override
    public String toString() {
        return "Cambio: " + estudiante.getApellido() + " en " + materia.getNombreMateria() + 
               " | Nota: " + notaAnterior + " -> " + notaNueva + " (" + fecha + ")";
    }
}