package frontend;

import backend.controlador.ControladorPrincipal;
import backend.eventos.EventoSistema;
import backend.eventos.ObservadorSistema;
import backend.modelo.Ejercicio;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

/**
 * Permite revisar la rutina ejercicio por ejercicio.
 * Usa navegación anterior/siguiente.
 */
public class VentanaRevision extends JDialog implements ObservadorSistema {
    private ControladorPrincipal controlador;
    private JTextArea areaDetalle;
    private JButton btnAnterior;
    private JButton btnSiguiente;
    private JLabel lblPosicion;
    private int indiceActual;

    public VentanaRevision(JFrame padre, ControladorPrincipal controlador) {
        super(padre, "Revisión de rutina", true);
        this.controlador = controlador;
        this.controlador.registrar(this);
        indiceActual = 0;

        setSize(620, 380);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        areaDetalle = new JTextArea();
        areaDetalle.setEditable(false);
        add(new JScrollPane(areaDetalle), BorderLayout.CENTER);

        JPanel inferior = new JPanel(new BorderLayout());
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        btnAnterior = new JButton("Volver");
        btnSiguiente = new JButton("Siguiente");
        JButton btnCerrar = new JButton("Cerrar");

        btnAnterior.addActionListener(e -> anterior());
        btnSiguiente.addActionListener(e -> siguiente());
        btnCerrar.addActionListener(e -> dispose());

        botones.add(btnAnterior);
        botones.add(btnSiguiente);
        botones.add(btnCerrar);

        lblPosicion = new JLabel("Sin rutina cargada.");
        inferior.add(lblPosicion, BorderLayout.NORTH);
        inferior.add(botones, BorderLayout.SOUTH);

        add(inferior, BorderLayout.SOUTH);

        mostrarActual();
    }

    private void mostrarActual() {
        Vector<Ejercicio> ejercicios = controlador.getRutinaActual().getEjercicios();

        if (ejercicios.isEmpty()) {
            areaDetalle.setText("No hay rutina generada todavía.");
            btnAnterior.setEnabled(false);
            btnSiguiente.setEnabled(false);
            lblPosicion.setText("Sin rutina cargada.");
            return;
        }

        if (indiceActual < 0) {
            indiceActual = 0;
        }
        if (indiceActual >= ejercicios.size()) {
            indiceActual = ejercicios.size() - 1;
        }

        Ejercicio ejercicio = ejercicios.get(indiceActual);
        areaDetalle.setText(
                "Nombre: " + ejercicio.getNombre() + "\n" +
                "Tipo: " + ejercicio.getTipo() + "\n" +
                "Nivel de intensidad: " + ejercicio.getIntensidad() + "\n" +
                "Tiempo estimado: " + ejercicio.getTiempoMinutos() + " min\n" +
                "Descripcion: " + ejercicio.getDescripcion() + "\n"
        );

        btnAnterior.setEnabled(indiceActual > 0);

        if (indiceActual == ejercicios.size() - 1) {
            btnSiguiente.setText("Resumen de la rutina");
        } else {
            btnSiguiente.setText("Siguiente");
        }

        lblPosicion.setText("Ejercicio " + (indiceActual + 1) + " de " + ejercicios.size());
    }

    private void anterior() {
        indiceActual--;
        mostrarActual();
    }

    private void siguiente() {
        Vector<Ejercicio> ejercicios = controlador.getRutinaActual().getEjercicios();
        if (ejercicios.isEmpty()) {
            return;
        }

        if (indiceActual == ejercicios.size() - 1) {
            VentanaResumen resumen = new VentanaResumen((JFrame) getParent(), controlador);
            resumen.setVisible(true);
            return;
        }

        indiceActual++;
        mostrarActual();
    }

    @Override
    public void actualizar(EventoSistema evento) {
        if ("RUTINA_GENERADA".equals(evento.getTipo())) {
            indiceActual = 0;
            mostrarActual();
        }
    }
}
