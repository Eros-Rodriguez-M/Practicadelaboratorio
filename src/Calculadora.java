import javax.swing.*;
import java.awt.event.*;

public class Calculadora extends JFrame implements ActionListener {

    private JLabel lblNum1, lblNum2, lblOp, lblResultado;
    private JTextField tfNum1, tfNum2;
    private JComboBox<String> cmbOperacion;
    private JButton btnCalcular;

    public Calculadora() {
        setLayout(null);
        setTitle("Calculadora Swing");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Número 1
        lblNum1 = new JLabel("Número 1:");
        lblNum1.setBounds(20, 20, 100, 25);
        add(lblNum1);

        tfNum1 = new JTextField();
        tfNum1.setBounds(130, 20, 120, 25);
        add(tfNum1);

        // Número 2
        lblNum2 = new JLabel("Número 2:");
        lblNum2.setBounds(20, 60, 100, 25);
        add(lblNum2);

        tfNum2 = new JTextField();
        tfNum2.setBounds(130, 60, 120, 25);
        add(tfNum2);

        // Operación
        lblOp = new JLabel("Operación:");
        lblOp.setBounds(20, 100, 100, 25);
        add(lblOp);

        String[] ops = { "Suma (+)", "Resta (-)", "Multiplicación (*)", "División (/)" };
        cmbOperacion = new JComboBox<>(ops);
        cmbOperacion.setBounds(130, 100, 180, 25);
        add(cmbOperacion);

        // Botón
        btnCalcular = new JButton("Calcular");
        btnCalcular.setBounds(130, 145, 120, 35);
        btnCalcular.addActionListener(this);
        add(btnCalcular);

        // Resultado
        lblResultado = new JLabel("Resultado: ---");
        lblResultado.setBounds(20, 200, 300, 30);
        add(lblResultado);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        try {
            double n1 = Double.parseDouble(tfNum1.getText().trim());
            double n2 = Double.parseDouble(tfNum2.getText().trim());
            int op = cmbOperacion.getSelectedIndex();

            double resultado = 0;

            switch (op) {
                case 0:
                    resultado = n1 + n2;
                    break;
                case 1:
                    resultado = n1 - n2;
                    break;
                case 2:
                    resultado = n1 * n2;
                    break;
                case 3:
                    if (n2 == 0) {
                        lblResultado.setText("Error: división por cero");
                        return;
                    }
                    resultado = n1 / n2;
                    break;
            }

            lblResultado.setText("Resultado: " + resultado);

        } catch (NumberFormatException ex) {
            lblResultado.setText("Error: ingresa números válidos");
        }
    }

    public static void main(String[] args) {
        Calculadora c = new Calculadora();
        c.setBounds(250, 200, 350, 280);
        c.setVisible(true);
    }
}