package backend.eventos;

/**
 * Evento simple para comunicar el backend con la interfaz.
 * Guarda el tipo del evento, un mensaje y un dato opcional.
 */
public class EventoSistema {
    private String tipo;
    private String mensaje;
    private Object dato;

    public EventoSistema(String tipo, String mensaje, Object dato) {
        this.tipo = tipo;
        this.mensaje = mensaje;
        this.dato = dato;
    }

    public String getTipo() { return tipo; }
    public String getMensaje() { return mensaje; }
    public Object getDato() { return dato; }
}
