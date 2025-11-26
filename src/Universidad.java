public class Universidad {
    private ListaEnlazada miembros;

    public Universidad() {
        this.miembros = new ListaEnlazada();
    }


    public void agregarMiembro(Object nuevoMiembro) {
        String apellidoNuevo = obtenerApellido(nuevoMiembro);


        if (miembros.esVacia() || apellidoNuevo.compareTo(obtenerApellido(miembros.getCabeza().getDato())) < 0) {
            miembros.agregarAlInicio(nuevoMiembro);
            return;
        }


        Nodo actual = miembros.getCabeza();
        while (actual.getSiguiente() != null) {
            String apellidoSiguiente = obtenerApellido(actual.getSiguiente().getDato());
            

            if (apellidoNuevo.compareTo(apellidoSiguiente) < 0) {
                break; 
            }
            actual = actual.getSiguiente();
        }


        Nodo nuevoNodo = new Nodo(nuevoMiembro);
        nuevoNodo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(nuevoNodo);
    }

    public void mostrarMiembros() {
        System.out.println("--- Miembros de la Universidad Ordenados ---");
        mostrarRecursivo(miembros.getCabeza());
    }

    private void mostrarRecursivo(Nodo nodo) {

        if (nodo == null) return;

        Object dato = nodo.getDato();
        if (dato instanceof Estudiante) {
            Estudiante e = (Estudiante) dato;
            System.out.println("[Estudiante] " + e.getApellido() + " " + e.getNombre());
        } else if (dato instanceof Profesor) {
            Profesor p = (Profesor) dato;
            System.out.println("[Profesor]   " + p.getApellido() + " " + p.getNombre());
        }

        mostrarRecursivo(nodo.getSiguiente());
    }


    private String obtenerApellido(Object obj) {
        if (obj instanceof Estudiante) {
            return ((Estudiante) obj).getApellido();
        } else if (obj instanceof Profesor) {
            return ((Profesor) obj).getApellido();
        }
        return "";
    }

    public void buscarMiembroBinario(String apellidoBuscado) {
        System.out.println("Buscando a '" + apellidoBuscado + "' usando Búsqueda Binaria...");


        Object[] miembrosArray = miembros.convertirAArray();

        int inicio = 0;
        int fin = miembrosArray.length - 1;
        boolean encontrado = false;

        while (inicio <= fin) {

            int medio = inicio + (fin - inicio) / 2;
            

            Object miembroDelMedio = miembrosArray[medio];
            String apellidoMedio = obtenerApellido(miembroDelMedio);


            int comparacion = apellidoBuscado.compareTo(apellidoMedio);

            if (comparacion == 0) {
                System.out.println("¡ENCONTRADO!");
                if (miembroDelMedio instanceof Estudiante) {
                    System.out.println("Es un Estudiante: " + ((Estudiante)miembroDelMedio).getNombre());
                } else {
                    System.out.println("Es un Profesor: " + ((Profesor)miembroDelMedio).getNombre());
                }
                encontrado = true;
                break; 
            } 
            
            if (comparacion < 0) {
                fin = medio - 1;
            } else {
                inicio = medio + 1;
            }
        }

        if (!encontrado) {
            System.out.println("El miembro '" + apellidoBuscado + "' no existe en la universidad.");
        }
    }
    
    
}
