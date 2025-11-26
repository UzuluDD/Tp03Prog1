public class GestorInscripciones {
    private Cola solicitudesPendientes;

    public GestorInscripciones() {
        this.solicitudesPendientes = new Cola();
    }

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.insertar(solicitud);
        System.out.println("--> Solicitud recibida de: " + solicitud.getEstudiante().getNombre());
    }

    public SolicitudInscripcion procesarSiguienteSolicitud() {
        if (solicitudesPendientes.esVacia()) {
            System.out.println("No hay solicitudes pendientes.");
            return null;
        }
        return (SolicitudInscripcion) solicitudesPendientes.quitar();
    }
    
    public SolicitudInscripcion verSiguienteSolicitud() {
         return (SolicitudInscripcion) solicitudesPendientes.verFrente();
    }

    public int cantidadSolicitudesPendientes() {
        return solicitudesPendientes.getTamano();
    }
}