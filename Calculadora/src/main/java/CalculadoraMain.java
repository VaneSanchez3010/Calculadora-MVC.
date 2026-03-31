import modelo.CalculadoraModelo;
import vista.CalculadoraVista;
import controlador.CalculadoraControlador;

public class CalculadoraMain {

    public static void main(String[] args) {

        CalculadoraModelo modelo = new CalculadoraModelo();
        CalculadoraVista vista = new CalculadoraVista();

        new CalculadoraControlador(modelo, vista);

        vista.setVisible(true);
    }
}