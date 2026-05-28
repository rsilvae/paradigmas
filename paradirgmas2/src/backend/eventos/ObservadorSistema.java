package backend.eventos;

/**
 * Interfaz del patrón observador.
 * Las ventanas la implementan para recibir notificaciones.
 */
public interface ObservadorSistema {
    void actualizar(EventoSistema evento);
}
