import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FormularioRegistro extends JFrame implements ActionListener {

    private JLabel lblNombre, lblApellido, lblEdad, lblTitulo;
    private JTextField tfNombre, tfApellido, tfEdad;
    private JButton btnRegistrar;

    public FormularioRegistro() {
        setLayout(null);
        setTitle("Formulario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Título
        lblTitulo = new JLabel("Formulario de Registro");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBounds(100, 15, 280, 30);
        add(lblTitulo);

        // Nombre
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 65, 100, 25);
        add(lblNombre);

        tfNombre = new JTextField();
        tfNombre.setBounds(130, 65, 220, 25);
        add(tfNombre);

        // Apellido
        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 105, 100, 25);
        add(lblApellido);

        tfApellido = new JTextField();
        tfApellido.setBounds(130, 105, 220, 25);
        add(tfApellido);

        // Edad
        lblEdad = new JLabel("Edad:");
        lblEdad.setBounds(20, 145, 100, 25);
        add(lblEdad);

        tfEdad = new JTextField();
        tfEdad.setBounds(130, 145, 80, 25);
        add(tfEdad);

        // Botón
        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(130, 195, 120, 35);
        btnRegistrar.addActionListener(this);
        add(btnRegistrar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRegistrar) {

            String nombre = tfNombre.getText().trim();
            String apellido = tfApellido.getText().trim();
            String edadStr = tfEdad.getText().trim();

            // Validación
            if (nombre.isEmpty() || apellido.isEmpty() || edadStr.isEmpty()) {
                setTitle("ERROR: Completa todos los campos");
                return;
            }

            try {
                int edad = Integer.parseInt(edadStr);
                setTitle(nombre + " " + apellido + " - " + edad + " años");
            } catch (NumberFormatException ex) {
                setTitle("ERROR: La edad debe ser un número");
            }
        }
    }

    public static void main(String[] args) {
        FormularioRegistro f = new FormularioRegistro();
        f.setBounds(200, 200, 400, 290);
        f.setVisible(true);
    }
}