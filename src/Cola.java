public class Cola {
    private Nodo frente;
    private Nodo ultimo;
    private int tamano;

    public Cola() {
        this.frente = null;
        this.ultimo = null;
        this.tamano = 0;
    }

    public void insertar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        
        if (esVacia()) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }
        tamano++;
    }


    public Object quitar() {
        if (esVacia()) {
            return null;
        }
        
        Object dato = frente.getDato();
        frente = frente.getSiguiente();

        if (frente == null) {
            ultimo = null;
        }
        
        tamano--;
        return dato;
    }

    public boolean esVacia() {
        return frente == null;
    }
    
    public int getTamano() {
        return tamano;
    }
    
    public Object verFrente() {
        return esVacia() ? null : frente.getDato();
    }
}