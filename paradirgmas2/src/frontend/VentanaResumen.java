package frontend;

import backend.controlador.ControladorPrincipal;
import backend.modelo.Rutina;

import javax.swing.*;
import java.awt.*;
import java.io.File;

/**
 * Muestra el resumen final de la rutina.
 */
public class VentanaResumen extends JDialog {

    public VentanaResumen(JFrame padre, ControladorPrincipal controlador) {
        super(padre, "Resumen de rutina", true);

        setSize(500, 320);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        JTextArea area = new JTextArea();
        area.setEditable(false);

        Rutina rutina = controlador.getRutinaActual();
        if (rutina == null || rutina.getEjercicios().isEmpty()) {
            area.setText("No hay rutina generada todavía.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("Resumen de la rutina\n");
            sb.append("--------------------\n");
            sb.append("Cantidad cardio: ").append(rutina.contarCardio()).append("\n");
            sb.append("Cantidad fuerza: ").append(rutina.contarFuerza()).append("\n");
            sb.append("Basico: ").append(rutina.contarPorIntensidad("Basico")).append("\n");
            sb.append("Intermedio: ").append(rutina.contarPorIntensidad("Intermedio")).append("\n");
            sb.append("Avanzado: ").append(rutina.contarPorIntensidad("Avanzado")).append("\n");
            sb.append("Alto rendimiento: ").append(rutina.contarPorIntensidad("Alto rendimiento")).append("\n");
            sb.append("Tiempo total estimado: ").append(rutina.getTiempoTotal()).append(" min\n");
            area.setText(sb.toString());
        }

        add(new JScrollPane(area), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnExportar = new JButton("Exportar TXT");
        JButton btnCerrar = new JButton("Cerrar");

        btnExportar.addActionListener(e -> exportar(controlador));
        btnCerrar.addActionListener(e -> dispose());

        panelBotones.add(btnExportar);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void exportar(ControladorPrincipal controlador) {
        try {
            Rutina rutina = controlador.getRutinaActual();
            if (rutina == null || rutina.getEjercicios().isEmpty()) {
                JOptionPane.showMessageDialog(this, "No hay rutina generada todavía.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            JFileChooser chooser = new JFileChooser();
            chooser.setDialogTitle("Guardar rutina como TXT");
            int seleccion = chooser.showSaveDialog(this);

            if (seleccion == JFileChooser.APPROVE_OPTION) {
                File archivo = chooser.getSelectedFile();
                if (!archivo.getName().toLowerCase().endsWith(".txt")) {
                    archivo = new File(archivo.getParentFile(), archivo.getName() + ".txt");
                }

                controlador.exportarRutinaActual(archivo);
                JOptionPane.showMessageDialog(this,
                        "Rutina exportada correctamente en:\n" + archivo.getAbsolutePath(),
                        "Exportación exitosa", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
