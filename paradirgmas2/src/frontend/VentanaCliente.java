package frontend;

import backend.controlador.ControladorPrincipal;
import backend.modelo.Cliente;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana simple para registrar clientes.
 */
public class VentanaCliente extends JDialog {
    private ControladorPrincipal controlador;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtObjetivo;

    public VentanaCliente(JFrame padre, ControladorPrincipal controlador) {
        super(padre, "Registrar cliente", true);
        this.controlador = controlador;

        setSize(420, 240);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(8, 8));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 6, 6));
        formulario.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        txtId = new JTextField();
        txtNombre = new JTextField();
        txtObjetivo = new JTextField();

        formulario.add(new JLabel("ID:"));
        formulario.add(txtId);
        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Objetivo:"));
        formulario.add(txtObjetivo);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.addActionListener(e -> guardarCliente());

        add(formulario, BorderLayout.CENTER);
        add(btnGuardar, BorderLayout.SOUTH);
    }

    private void guardarCliente() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String objetivo = txtObjetivo.getText().trim();

            if (nombre.isEmpty() || objetivo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            controlador.registrarCliente(new Cliente(id, nombre, objetivo));
            JOptionPane.showMessageDialog(this, "Cliente registrado correctamente.");
            dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser numérico.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
