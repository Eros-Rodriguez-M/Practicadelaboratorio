import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AppConMenu extends JFrame implements ActionListener {

    private JMenuBar menuBar;
    private JMenu menuVista, menuVentana, menuAyuda;
    private JMenuItem miRojo, miAzul, miVerde, miBlanco;
    private JMenuItem mi800, mi1024, miSalir, miAcerca;
    private JLabel lblInfo;

    public AppConMenu() {
        setLayout(null);
        setTitle("Aplicación con Menú");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Barra de menú
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Menú Vista
        menuVista = new JMenu("Vista");
        menuBar.add(menuVista);

        miRojo = new JMenuItem("Fondo Rojo");
        miAzul = new JMenuItem("Fondo Azul");
        miVerde = new JMenuItem("Fondo Verde");
        miBlanco = new JMenuItem("Restaurar fondo");

        miRojo.addActionListener(this);
        miAzul.addActionListener(this);
        miVerde.addActionListener(this);
        miBlanco.addActionListener(this);

        menuVista.add(miRojo);
        menuVista.add(miAzul);
        menuVista.add(miVerde);
        menuVista.addSeparator();
        menuVista.add(miBlanco);

        // Menú Ventana
        menuVentana = new JMenu("Ventana");
        menuBar.add(menuVentana);

        mi800 = new JMenuItem("800 x 600");
        mi1024 = new JMenuItem("1024 x 768");
        miSalir = new JMenuItem("Salir");

        mi800.addActionListener(this);
        mi1024.addActionListener(this);
        miSalir.addActionListener(this);

        menuVentana.add(mi800);
        menuVentana.add(mi1024);
        menuVentana.addSeparator();
        menuVentana.add(miSalir);

        // Menú Ayuda
        menuAyuda = new JMenu("Ayuda");
        menuBar.add(menuAyuda);

        miAcerca = new JMenuItem("Acerca de...");
        miAcerca.addActionListener(this);
        menuAyuda.add(miAcerca);

        // Contenido
        lblInfo = new JLabel("Usa el menú para interactuar");
        lblInfo.setBounds(20, 20, 300, 30);
        add(lblInfo);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        Container fondo = getContentPane();

        if (src == miRojo) {
            fondo.setBackground(Color.RED);
        } else if (src == miAzul) {
            fondo.setBackground(Color.BLUE);
        } else if (src == miVerde) {
            fondo.setBackground(Color.GREEN);
        } else if (src == miBlanco) {
            fondo.setBackground(null);
        } else if (src == mi800) {
            setSize(800, 600);
        } else if (src == mi1024) {
            setSize(1024, 768);
        } else if (src == miSalir) {
            System.exit(0);
        } else if (src == miAcerca) {
            JOptionPane.showMessageDialog(this,
                    "Práctica de Menú\nVersión 1.0",
                    "Acerca de",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        AppConMenu app = new AppConMenu();
        app.setBounds(150, 100, 600, 400);
        app.setVisible(true);
    }
}