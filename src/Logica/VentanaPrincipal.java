package Logica;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaPrincipal {
    private JScrollBar scrollBar1;
    private JProgressBar progressBar1;

    public VentanaPrincipal() {
        IniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = txtUsuario.getText();
                String Pass = new String(txtpassword.getPassword());
                if(user.equals("Diego") && Pass.equals("123")) JOptionPane.showMessageDialog(null, "Usuario verificado correctamente");
                else JOptionPane.showMessageDialog(null, "Usuario incorrecto");

            }
        });
        verContraseñaCheckBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(verContraseñaCheckBox.isSelected()) txtpassword.setEchoChar((char)0);
                else txtpassword.setEchoChar('*');
            }
        });
    }

    public JButton getBonton2Button() {
        return bonton2Button;
    }

    public void setBonton2Button(JButton bonton2Button) {
        this.bonton2Button = bonton2Button;
    }

    public JProgressBar getProgressBar1() {
        return progressBar1;
    }

    public void setProgressBar1(JProgressBar progressBar1) {
        this.progressBar1 = progressBar1;
    }

    public JScrollBar getScrollBar1() {
        return scrollBar1;
    }

    public void setScrollBar1(JScrollBar scrollBar1) {
        this.scrollBar1 = scrollBar1;
    }

    public JButton getTdgdghdtghretwButton() {
        return tdgdghdtghretwButton;
    }

    public void setTdgdghdtghretwButton(JButton tdgdghdtghretwButton) {
        this.tdgdghdtghretwButton = tdgdghdtghretwButton;
    }

    public JTextPane getTextPane1() {
        return textPane1;
    }

    public void setTextPane1(JTextPane textPane1) {
        this.textPane1 = textPane1;
    }

    public JButton getBoton1Button() {
        return boton1Button;
    }

    public void setBoton1Button(JButton boton1Button) {
        this.boton1Button = boton1Button;
    }

    public JTextField getTextField1() {
        return txtUsuario;
    }

    public void setTextField1(JTextField textField1) {
        this.txtUsuario = textField1;
    }

    public JPanel getVentanapri() {
        return ventanapri;
    }

    public void setVentanapri(JPanel ventanapri) {
        this.ventanapri = ventanapri;
    }

    private JButton bonton2Button;
    private JButton tdgdghdtghretwButton;
    private JButton boton1Button;
    private JTextPane textPane1;
    private JTextField txtUsuario;
    private JPanel ventanapri;
    private JButton VentanaEmer;
    private JButton clickButton;
    private JLabel MensajeBienve;
    private JLabel etiqueta;
    private JLabel Mensajeinfp;
    private JPasswordField txtpassword;
    private JCheckBox verContraseñaCheckBox;
    private JButton IniciarSesion;
}
