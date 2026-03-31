package controlador;

import modelo.CalculadoraModelo;
import vista.CalculadoraVista;

public class CalculadoraControlador {

    private CalculadoraModelo modelo;
    private CalculadoraVista vista;

    public CalculadoraControlador(CalculadoraModelo modelo, CalculadoraVista vista) {
        this.modelo = modelo;
        this.vista = vista;

        vista.SUMAButton.addActionListener(e -> sumar());
        vista.RESTAButton.addActionListener(e -> restar());
        vista.MULTIPLICACIONButton.addActionListener(e -> multiplicar());
        vista.DIVISIONButton.addActionListener(e -> dividir());
    }

    private double getNumero1() {
        return Double.parseDouble(vista.digito1TextField.getText());
    }

    private double getNumero2() {
        return Double.parseDouble(vista.digito2TextField.getText());
    }

    private void setResultado(double resultado) {
        vista.resultadoTextField.setText(String.valueOf(resultado));
    }

    private void mostrarError() {
        vista.resultadoTextField.setText("Error");
    }

    private void sumar() {
        try {
            setResultado(modelo.sumar(getNumero1(), getNumero2()));
        } catch (Exception e) {
            mostrarError();
        }
    }

    private void restar() {
        try {
            setResultado(modelo.restar(getNumero1(), getNumero2()));
        } catch (Exception e) {
            mostrarError();
        }
    }

    private void multiplicar() {
        try {
            setResultado(modelo.multiplicar(getNumero1(), getNumero2()));
        } catch (Exception e) {
            mostrarError();
        }
    }

    private void dividir() {
        try {
            setResultado(modelo.dividir(getNumero1(), getNumero2()));
        } catch (Exception e) {
            mostrarError();
        }
    }
}
