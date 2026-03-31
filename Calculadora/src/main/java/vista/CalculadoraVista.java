package vista;

import javax.swing.*;

public class CalculadoraVista extends JFrame {
    private JPanel panelPrincipal;
    public JButton SUMAButton;
    public JButton RESTAButton;
    public JButton MULTIPLICACIONButton;
    public JButton DIVISIONButton;
    public JTextField digito1TextField;
    public JTextField digito2TextField;
    public JTextField resultadoTextField;

    public CalculadoraVista() {
        setTitle("Calculadora MVC");
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }
}