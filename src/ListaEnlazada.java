public class ListaEnlazada {
    private Nodo cabeza;
    private int tamano;

    public ListaEnlazada() {
        this.cabeza = null;
        this.tamano = 0;
    }

    public void agregar(Object obj) {
        Nodo nuevo = new Nodo(obj);
        
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevo);
            nuevo.setAnterior(actual); 
        }
        tamano++;
    }

    public Nodo getCabeza() { return cabeza; }
    public boolean esVacia() { return cabeza == null; }
    
    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(this.cabeza);
        this.cabeza = nuevo;             
        this.tamano++;
    }

    public Object[] convertirAArray() {
        int tamano = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            tamano++;
            actual = actual.getSiguiente();
        }
        
        Object[] array = new Object[tamano];
        
        actual = cabeza;
        int indice = 0;
        while (actual != null) {
            array[indice] = actual.getDato();
            actual = actual.getSiguiente();
            indice++;
        }
        
        return array;
    }
}
