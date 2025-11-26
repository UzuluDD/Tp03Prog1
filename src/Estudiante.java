public class Estudiante {

    private Integer edad;
    private String nombre;
    private String apellido;
    private String carrera;
    private Float promedio;
    private ListaEnlazada materias; 

    private Pila tareasPendientes; 

    public Estudiante() {
        this.materias = new ListaEnlazada();

        this.tareasPendientes = new Pila(); 
    }

    public Integer getEdad(){ return this.edad; }
    public void setEdad(Integer edad){
        if (edad < 16){
            System.out.println("edad no valida");
            this.edad = -1; 
        } else {
            this.edad = edad;
        }
    }

    public String getNombre(){ return this.nombre; }
    public void setNombre(String nombre){ this.nombre = nombre; }

    public String getApellido(){ return this.apellido; }
    public void setApellido(String apellido){ this.apellido = apellido; }

    public String getCarrera(){ return this.carrera; }
    public void setCarrera(String carrera){ this.carrera = carrera; }

    public ListaEnlazada getMaterias(){ return this.materias; }

    public void agregarMateria(Materia materia){
        this.materias.agregar(materia);
        this.promedio = calcularPromedio();
    }

    public Float getPromedio(){ return this.promedio; }

    public Float calcularPromedio() {
        if (materias.esVacia()) return 0.0f;
        return calcularPromedioRecursivo(materias.getCabeza(), 0.0f, 0);
    }

    private Float calcularPromedioRecursivo(Nodo nodoActual, float suma, int cantidad) {
        if (nodoActual == null) {
            if (cantidad == 0) return 0.0f;
            return suma / cantidad;
        }
        Object dato = nodoActual.getDato();
        Materia materia = (Materia) dato;
        float nuevaSuma = suma + materia.getCalificacion();
        return calcularPromedioRecursivo(nodoActual.getSiguiente(), nuevaSuma, cantidad + 1);
    }


    public void agregarTarea(Tarea tarea) {
        this.tareasPendientes.insertar(tarea);
        System.out.println(" + Tarea agregada a " + this.nombre + ": " + tarea.getDescripcion());
    }

    public void completarUltimaTarea() {
        if (tareasPendientes.esVacia()) {
            System.out.println(" - " + this.nombre + " no tiene tareas pendientes.");
            return;
        }

        Tarea tareaCompletada = (Tarea) tareasPendientes.quitar();
        System.out.println(" x Tarea completada por " + this.nombre + ": " + tareaCompletada.getDescripcion());
    }

    public void verProximaTarea() {
        if (tareasPendientes.esVacia()) {
            System.out.println(" - No hay tareas pendientes.");
            return;
        }
        Tarea proxima = (Tarea) tareasPendientes.verTope();
        System.out.println(" ? Próxima tarea de " + this.nombre + ": " + proxima.toString());
    }
}