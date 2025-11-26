public class App {
    public static void main(String[] args) {
        System.out.println("=== PARTE 1: SISTEMA UNIVERSITARIO (LISTAS Y RECURSIVIDAD) ===\n");


        Materia mat1 = new Materia(); mat1.setNombreMateria("Matematicas"); mat1.setCalificacion(9.0f);
        Materia mat2 = new Materia(); mat2.setNombreMateria("Base de Datos"); mat2.setCalificacion(8.5f);
        Materia mat3 = new Materia(); mat3.setNombreMateria("Programacion"); mat3.setCalificacion(10.0f);

        Profesor prof1 = new Profesor(); prof1.setNombre("Mario"); prof1.setApellido("Bros"); prof1.setTitulo("Ingeniero"); prof1.agregarMateria(mat3);
        Profesor prof2 = new Profesor(); prof2.setNombre("Juliana"); prof2.setApellido("Alvarez"); prof2.setTitulo("Licenciada"); prof2.agregarMateria(mat1);

        Estudiante est1 = new Estudiante(); est1.setNombre("Juan"); est1.setApellido("Olguin"); est1.setCarrera("Sistemas"); est1.agregarMateria(mat1); est1.agregarMateria(mat2);
        Estudiante est2 = new Estudiante(); est2.setNombre("Fabricio"); est2.setApellido("Bendoleña"); est2.setCarrera("Sistemas"); est2.agregarMateria(mat3);

        System.out.println("--- Universidad Ordenada ---");
        Universidad uni = new Universidad();
        uni.agregarMiembro(prof1); uni.agregarMiembro(prof2); uni.agregarMiembro(est1); uni.agregarMiembro(est2);
        uni.mostrarMiembros();

        System.out.println("\n--- Búsqueda Binaria ---");
        uni.buscarMiembroBinario("Olguin"); 


        System.out.println("\n\n=== PARTE 2: HISTORIAL DE CAMBIOS (PILAS GLOBAL) ===\n");
        HistorialCambios sistemaHistorial = new HistorialCambios();
        
        float notaVieja1 = mat1.getCalificacion();
        mat1.setCalificacion(10.0f);
        sistemaHistorial.registrarCambio(new CambioNota(est1, mat1, notaVieja1, 10.0f));

        System.out.println("Deshaciendo cambio...");
        CambioNota ultimo = sistemaHistorial.deshacerUltimoCambio();
        if (ultimo != null) mat1.setCalificacion(ultimo.getNotaAnterior());


        System.out.println("\n\n=== PARTE 3: GESTOR DE INSCRIPCIONES (COLAS) ===\n");
        GestorInscripciones gestor = new GestorInscripciones();
        gestor.agregarSolicitud(new SolicitudInscripcion(est1, mat3));
        gestor.agregarSolicitud(new SolicitudInscripcion(est2, mat1));
        
        System.out.println("Procesando inscripción de: " + gestor.procesarSiguienteSolicitud().getEstudiante().getNombre());


        System.out.println("\n\n=== PARTE 4: TAREAS DEL ESTUDIANTE (PILA INTERNA) ===\n");
        est1.agregarTarea(new Tarea("TP Listas", mat3, "Hoy", "Alta"));
        est1.agregarTarea(new Tarea("Leer SQL", mat2, "Mañana", "Media"));
        est1.completarUltimaTarea();


        System.out.println("\n\n=== PARTE 5: TURNOS DE CONSULTA (COLA DE PROFESOR) ===\n");
        

        System.out.println("--- Estudiantes solicitando consulta con Prof. Alvarez ---");
        
        TurnoConsulta turno1 = new TurnoConsulta(est1, "Duda sobre arrays", "10:00", 15);
        prof2.agregarEstudianteACola(turno1);
        
        TurnoConsulta turno2 = new TurnoConsulta(est2, "Corrección de parcial", "10:15", 20);
        prof2.agregarEstudianteACola(turno2);
        
        TurnoConsulta siguiente = prof2.verSiguienteEnCola();
        if (siguiente != null) {
            System.out.println(" ? Siguiente en espera: " + siguiente.getEstudiante().getNombre());
        }

        System.out.println("\n--- Comenzando atención ---");
        prof2.atenderSiguienteEstudiante(); 

        prof2.atenderSiguienteEstudiante(); 

        prof2.atenderSiguienteEstudiante();
        
        System.out.println("\n=== FIN DEL SISTEMA INTEGRAL ===");
    }
}