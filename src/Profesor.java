public class Profesor {
    private String nombre;
    private String apellido;
    private String titulo;
    
    private ListaEnlazada materiasAsignadas;
    private Cola colaConsultas; 

    public Profesor() {
        this.materiasAsignadas = new ListaEnlazada();
        this.colaConsultas = new Cola(); 
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public ListaEnlazada getMateriasAsignadas() { return materiasAsignadas; }

    public void agregarMateria(Materia materia) {
        this.materiasAsignadas.agregar(materia);
    }

    public void mostrarMaterias() {
        System.out.println("Materias dictadas por " + nombre + " " + apellido + ":");
        if (materiasAsignadas.esVacia()) {
            System.out.println(" - No tiene materias asignadas.");
            return;
        }
        Nodo actual = materiasAsignadas.getCabeza();
        while (actual != null) {
            Materia mat = (Materia) actual.getDato();
            System.out.println(" - " + mat.getNombreMateria());
            actual = actual.getSiguiente();
        }
    }

    public void agregarEstudianteACola(TurnoConsulta turno) {
        this.colaConsultas.insertar(turno);
        System.out.println(" + Turno asignado a " + turno.getEstudiante().getApellido() + " para consultar con Prof. " + this.apellido);
    }

    public void atenderSiguienteEstudiante() {
        if (colaConsultas.esVacia()) {
            System.out.println(" - No hay alumnos esperando consulta.");
            return;
        }

        TurnoConsulta turno = (TurnoConsulta) colaConsultas.quitar();
        System.out.println(" v Atendiendo a: " + turno.getEstudiante().getNombre() + " " + turno.getEstudiante().getApellido());
        System.out.println("   Motivo: " + turno.getMotivo());
    }

    public TurnoConsulta verSiguienteEnCola() {
        if (colaConsultas.esVacia()) return null;
        return (TurnoConsulta) colaConsultas.verFrente();
    }
    

    public void atenderTodosRecursivo() {
        System.out.println("--- Iniciando atención masiva (Recursiva) ---");
        procesarColaRecursiva(this.colaConsultas);
    }

    private void procesarColaRecursiva(Cola cola) {

        if (cola.esVacia()) {
            return;
        }


        TurnoConsulta turno = (TurnoConsulta) cola.quitar();
        System.out.println(" [REC] Atendiendo a: " + turno.getEstudiante().getApellido());

        procesarColaRecursiva(cola);
    }
}