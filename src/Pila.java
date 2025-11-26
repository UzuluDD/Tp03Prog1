public class Pila {
    private Nodo tope;

    public Pila() {
        this.tope = null;
    }

    public void insertar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(this.tope); 
        this.tope = nuevo;
    }


    public Object quitar() {
        if (esVacia()) {
            return null;
        }
        Object dato = tope.getDato();
        tope = tope.getSiguiente();
        return dato;
    }

    public Object verTope() {
        return esVacia() ? null : tope.getDato();
    }

    public boolean esVacia() {
        return tope == null;
    }
}