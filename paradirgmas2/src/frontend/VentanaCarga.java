package frontend;

import backend.controlador.ControladorPrincipal;
import backend.excepciones.ArchivoNoEncontradoException;
import backend.excepciones.DatosIncompletosException;
import backend.excepciones.FormatoArchivoInvalidoException;

import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Ventana para escoger archivo y cargar ejercicios.
 */
public class VentanaCarga extends JDialog {
    private ControladorPrincipal controlador;
    private JTextArea areaEstado;

    public VentanaCarga(JFrame padre, ControladorPrincipal controlador) {
        super(padre, "Carga de ejercicios", true);
        this.controlador = controlador;

        setSize(520, 280);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        JLabel lbl = new JLabel("Seleccione un archivo de texto con ejercicios", SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 14));

        areaEstado = new JTextArea(6, 30);
        areaEstado.setEditable(false);

        JButton btnSeleccionar = new JButton("Elegir archivo y cargar");
        btnSeleccionar.addActionListener(e -> cargarArchivo());

        add(lbl, BorderLayout.NORTH);
        add(new JScrollPane(areaEstado), BorderLayout.CENTER);
        add(btnSeleccionar, BorderLayout.SOUTH);
    }

    private void cargarArchivo() {
        JFileChooser chooser = new JFileChooser();
        int seleccion = chooser.showOpenDialog(this);

        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            try {
                controlador.cargarEjercicios(archivo);
                areaEstado.setText("Carga exitosa.\n\n" + controlador.obtenerResumenCarga());
            } catch (ArchivoNoEncontradoException | FormatoArchivoInvalidoException | DatosIncompletosException ex) {
                areaEstado.setText("Error al cargar:\n" + ex.getMessage());
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                areaEstado.setText("Error inesperado:\n" + ex.getMessage());
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
