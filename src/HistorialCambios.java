public class HistorialCambios {
    private Pila historial;

    public HistorialCambios() {
        this.historial = new Pila();
    }

    public void registrarCambio(CambioNota cambio) {
        historial.insertar(cambio);
        System.out.println("--> Cambio guardado en historial.");
    }

    public CambioNota deshacerUltimoCambio() {
        if (historial.esVacia()) {
            System.out.println("No hay cambios para deshacer.");
            return null;
        }
        return (CambioNota) historial.quitar();
    }
}