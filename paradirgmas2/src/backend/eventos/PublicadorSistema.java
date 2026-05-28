package backend.eventos;

import java.util.Vector;

/**
 * Implementa la parte "publicador" del sistema de eventos.
 * El backend avisa y el frontend se actualiza.
 */
public class PublicadorSistema {
    private Vector<ObservadorSistema> observadores;

    public PublicadorSistema() {
        observadores = new Vector<>();
    }

    public void registrar(ObservadorSistema observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void eliminar(ObservadorSistema observador) {
        observadores.remove(observador);
    }

    public void notificar(EventoSistema evento) {
        for (ObservadorSistema observador : observadores) {
            observador.actualizar(evento);
        }
    }
}
