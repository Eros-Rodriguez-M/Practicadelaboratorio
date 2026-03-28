import javax.swing.*;
import java.awt.event.*;

public class EditorNotas extends JFrame implements ActionListener {

    private JTextArea areaNota;
    private JScrollPane scroll;
    private JTextField tfBuscar;
    private JButton btnContar, btnBuscar, btnLimpiar;
    private JLabel lblEstado;

    public EditorNotas() {
        setLayout(null);
        setTitle("Editor de Notas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Área de texto
        areaNota = new JTextArea();
        areaNota.setLineWrap(true);
        areaNota.setWrapStyleWord(true);

        scroll = new JScrollPane(areaNota);
        scroll.setBounds(10, 10, 560, 280);
        add(scroll);

        // Campo buscar
        tfBuscar = new JTextField();
        tfBuscar.setBounds(10, 310, 200, 30);
        add(tfBuscar);

        // Botón buscar
        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(220, 310, 100, 30);
        btnBuscar.addActionListener(this);
        add(btnBuscar);

        // Botón contar
        btnContar = new JButton("Contar palabras");
        btnContar.setBounds(330, 310, 140, 30);
        btnContar.addActionListener(this);
        add(btnContar);

        // Botón limpiar
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(480, 310, 90, 30);
        btnLimpiar.addActionListener(this);
        add(btnLimpiar);

        // Estado
        lblEstado = new JLabel("Listo.");
        lblEstado.setBounds(10, 360, 560, 25);
        add(lblEstado);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String texto = areaNota.getText();

        // Contar palabras
        if (e.getSource() == btnContar) {
            if (texto.trim().isEmpty()) {
                lblEstado.setText("El área está vacía.");
            } else {
                String[] palabras = texto.trim().split("\\s+");
                lblEstado.setText("Total de palabras: " + palabras.length);
            }
        }

        // Buscar palabra
        if (e.getSource() == btnBuscar) {
            String termino = tfBuscar.getText().trim();

            if (termino.isEmpty()) {
                lblEstado.setText("Escribe algo para buscar.");
                return;
            }

            if (texto.contains(termino)) {
                lblEstado.setText("Encontrado: " + termino);
            } else {
                lblEstado.setText("No se encontró: " + termino);
            }
        }

        // Limpiar
        if (e.getSource() == btnLimpiar) {
            areaNota.setText("");
            tfBuscar.setText("");
            lblEstado.setText("Listo.");
        }
    }

    public static void main(String[] args) {
        EditorNotas editor = new EditorNotas();
        editor.setBounds(150, 100, 600, 430);
        editor.setVisible(true);
    }
}