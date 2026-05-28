package frontend;

import backend.controlador.ControladorPrincipal;
import backend.modelo.Cliente;
import backend.modelo.Rutina;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana para generar la rutina según tipos e intensidad.
 */
public class VentanaGeneracion extends JDialog {
    private ControladorPrincipal controlador;
    private JComboBox<Cliente> comboClientes;
    private JTextField txtSemana;
    private JTextField txtCardio;
    private JTextField txtFuerza;
    private JComboBox<String> comboIntensidadCardio;
    private JComboBox<String> comboIntensidadFuerza;
    private JTextArea areaSalida;

    public VentanaGeneracion(JFrame padre, ControladorPrincipal controlador) {
        super(padre, "Generación de rutina", true);
        this.controlador = controlador;

        setSize(640, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        add(crearFormulario(), BorderLayout.NORTH);
        add(crearSalida(), BorderLayout.CENTER);
        add(crearBotonera(), BorderLayout.SOUTH);

        refrescarClientes();
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        comboClientes = new JComboBox<>();
        txtCardio = new JTextField("2");
        txtFuerza = new JTextField("2");
        txtSemana = new JTextField("1");

        comboIntensidadCardio = new JComboBox<>(new String[]{"Basico", "Intermedio", "Avanzado", "Alto rendimiento"});
        comboIntensidadFuerza = new JComboBox<>(new String[]{"Basico", "Intermedio", "Avanzado", "Alto rendimiento"});

        panel.add(new JLabel("Cliente:"));
        panel.add(comboClientes);
        panel.add(new JLabel("Cantidad cardio:"));
        panel.add(txtCardio);
        panel.add(new JLabel("Cantidad fuerza:"));
        panel.add(txtFuerza);
        panel.add(new JLabel("Intensidad cardio:"));
        panel.add(comboIntensidadCardio);
        panel.add(new JLabel("Intensidad fuerza:"));
        panel.add(comboIntensidadFuerza);
        panel.add(new JLabel("Semana actual:"));
        panel.add(txtSemana);

        return panel;
    }

    private JScrollPane crearSalida() {
        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        return new JScrollPane(areaSalida);
    }

    private JPanel crearBotonera() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btnGenerar = new JButton("Generar");
        JButton btnActualizar = new JButton("Actualizar clientes");

        btnGenerar.addActionListener(e -> generar());
        btnActualizar.addActionListener(e -> refrescarClientes());

        panel.add(btnGenerar);
        panel.add(btnActualizar);
        return panel;
    }

    private void refrescarClientes() {
        comboClientes.removeAllItems();
        for (Cliente cliente : controlador.getClientes()) {
            comboClientes.addItem(cliente);
        }
    }

    private void generar() {
        try {
            Cliente cliente = (Cliente) comboClientes.getSelectedItem();
            if (cliente == null) {
                JOptionPane.showMessageDialog(this, "Registre al menos un cliente.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int cardio = Integer.parseInt(txtCardio.getText().trim());
            int fuerza = Integer.parseInt(txtFuerza.getText().trim());
            int semana = Integer.parseInt(txtSemana.getText().trim());
            String intensidadCardio = (String) comboIntensidadCardio.getSelectedItem();
            String intensidadFuerza = (String) comboIntensidadFuerza.getSelectedItem();

            Rutina rutina = controlador.generarRutina(cardio, intensidadCardio, fuerza, intensidadFuerza, cliente, semana);

            StringBuilder sb = new StringBuilder();
            sb.append("Rutina generada para: ").append(cliente.getNombreCliente()).append("\n");
            sb.append("Ejercicios seleccionados: ").append(rutina.getEjercicios().size()).append("\n");
            sb.append(rutina.resumenRutina()).append("\n");
            sb.append("Detalle:\n");
            for (int i = 0; i < rutina.getEjercicios().size(); i++) {
                sb.append(i + 1).append(". ").append(rutina.getEjercicios().get(i).resumen()).append("\n");
            }

            areaSalida.setText(sb.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad y semana deben ser numéricas.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
