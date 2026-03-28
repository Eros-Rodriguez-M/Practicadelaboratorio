import javax.swing.*;
import java.awt.event.*;

public class Cotizador extends JFrame implements ActionListener {

    private JLabel lblPlan, lblExtras, lblTotal;
    private JRadioButton rBasico, rProfesional, rEmpresarial;
    private ButtonGroup grupoPlanes;

    private JCheckBox chkSoporte, chkBackup, chkSeguridad;
    private JButton btnCotizar;

    public Cotizador() {
        setLayout(null);
        setTitle("Cotizador de Servicios");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Planes
        lblPlan = new JLabel("Selecciona tu plan:");
        lblPlan.setBounds(20, 15, 200, 25);
        add(lblPlan);

        grupoPlanes = new ButtonGroup();

        rBasico = new JRadioButton("Básico $199");
        rProfesional = new JRadioButton("Profesional $399");
        rEmpresarial = new JRadioButton("Empresarial $799");

        rBasico.setBounds(20, 45, 200, 25);
        rProfesional.setBounds(20, 75, 200, 25);
        rEmpresarial.setBounds(20, 105, 200, 25);

        rBasico.setSelected(true);

        grupoPlanes.add(rBasico);
        grupoPlanes.add(rProfesional);
        grupoPlanes.add(rEmpresarial);

        add(rBasico);
        add(rProfesional);
        add(rEmpresarial);

        // Extras
        lblExtras = new JLabel("Servicios adicionales:");
        lblExtras.setBounds(20, 140, 200, 25);
        add(lblExtras);

        chkSoporte = new JCheckBox("Soporte +$99");
        chkBackup = new JCheckBox("Backup +$49");
        chkSeguridad = new JCheckBox("Seguridad +$79");

        chkSoporte.setBounds(20, 170, 200, 25);
        chkBackup.setBounds(20, 200, 200, 25);
        chkSeguridad.setBounds(20, 230, 200, 25);

        add(chkSoporte);
        add(chkBackup);
        add(chkSeguridad);

        // Botón
        btnCotizar = new JButton("Calcular total");
        btnCotizar.setBounds(20, 270, 150, 35);
        btnCotizar.addActionListener(this);
        add(btnCotizar);

        // Resultado
        lblTotal = new JLabel("Total: $0");
        lblTotal.setBounds(20, 320, 250, 30);
        add(lblTotal);
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {

        int total = 0;

        // Plan seleccionado
        if (rBasico.isSelected()) total += 199;
        else if (rProfesional.isSelected()) total += 399;
        else if (rEmpresarial.isSelected()) total += 799;

        // Extras
        if (chkSoporte.isSelected()) total += 99;
        if (chkBackup.isSelected()) total += 49;
        if (chkSeguridad.isSelected()) total += 79;

        lblTotal.setText("Total: $" + total + " MXN");
    }

    public static void main(String[] args) {
        Cotizador c = new Cotizador();
        c.setBounds(200, 150, 300, 400);
        c.setVisible(true);
    }
}