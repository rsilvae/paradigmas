package frontend;

import backend.controlador.ControladorPrincipal;
import backend.eventos.EventoSistema;
import backend.eventos.ObservadorSistema;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación.
 * Muestra estadísticas y abre el resto de ventanas.
 */
public class VentanaPrincipal extends JFrame implements ObservadorSistema {
    private ControladorPrincipal controlador;

    private JLabel lblTotal;
    private JLabel lblTiempo;
    private JLabel lblCardio;
    private JLabel lblFuerza;
    private JLabel lblMensaje;

    public VentanaPrincipal(ControladorPrincipal controlador) {
        this.controlador = controlador;
        this.controlador.registrar(this);

        setTitle("Sistema de rutinas de entrenamiento");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(780, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        add(crearPanelSuperior(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelInferior(), BorderLayout.SOUTH);

        actualizarPanelEstadisticas();
    }

    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new GridLayout(2, 1));

        JLabel titulo = new JLabel("Sistema de gestión de rutinas de entrenamiento", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel subtitulo = new JLabel("Frontend Swing + Backend modular + eventos", SwingConstants.CENTER);
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 12));

        panel.add(titulo);
        panel.add(subtitulo);
        return panel;
    }

    private JPanel crearPanelCentral() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 8, 8));
        panel.setBorder(BorderFactory.createTitledBorder("Resumen de ejercicios cargados"));

        lblTotal = new JLabel();
        lblTiempo = new JLabel();
        lblCardio = new JLabel();
        lblFuerza = new JLabel();

        panel.add(new JLabel("Total ejercicios:"));
        panel.add(lblTotal);
        panel.add(new JLabel("Tiempo total disponible:"));
        panel.add(lblTiempo);
        panel.add(new JLabel("Cantidad cardio:"));
        panel.add(lblCardio);
        panel.add(new JLabel("Cantidad fuerza:"));
        panel.add(lblFuerza);

        return panel;
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnCargar = new JButton("Cargar ejercicios");
        JButton btnCliente = new JButton("Registrar cliente");
        JButton btnGenerar = new JButton("Generar rutina");
        JButton btnRevisar = new JButton("Revisar rutina");
        JButton btnResumen = new JButton("Resumen rutina");

        btnCargar.addActionListener(e -> new VentanaCarga(this, controlador).setVisible(true));
        btnCliente.addActionListener(e -> new VentanaCliente(this, controlador).setVisible(true));
        btnGenerar.addActionListener(e -> new VentanaGeneracion(this, controlador).setVisible(true));
        btnRevisar.addActionListener(e -> new VentanaRevision(this, controlador).setVisible(true));
        btnResumen.addActionListener(e -> new VentanaResumen(this, controlador).setVisible(true));

        botones.add(btnCargar);
        botones.add(btnCliente);
        botones.add(btnGenerar);
        botones.add(btnRevisar);
        botones.add(btnResumen);

        lblMensaje = new JLabel("Listo para iniciar.");
        lblMensaje.setBorder(BorderFactory.createEmptyBorder(4, 10, 8, 10));

        panel.add(botones, BorderLayout.CENTER);
        panel.add(lblMensaje, BorderLayout.SOUTH);
        return panel;
    }

    private void actualizarPanelEstadisticas() {
        lblTotal.setText(String.valueOf(controlador.getCantidadTotalEjercicios()));
        lblTiempo.setText(controlador.getTiempoTotalDisponible() + " min");
        lblCardio.setText(String.valueOf(controlador.contarPorTipo("Cardiovascular")));
        lblFuerza.setText(String.valueOf(controlador.contarPorTipo("Fuerza")));
    }

    @Override
    public void actualizar(EventoSistema evento) {
        actualizarPanelEstadisticas();
        lblMensaje.setText(evento.getMensaje());

        if ("RUTINA_GENERADA".equals(evento.getTipo())) {
            JOptionPane.showMessageDialog(this, evento.getMensaje(), "Rutina generada", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
