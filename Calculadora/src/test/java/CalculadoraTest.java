import modelo.CalculadoraModelo;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculadoraTest {

    CalculadoraModelo calc = new CalculadoraModelo();

    @Test
    public void testSuma() {
        assertEquals(5.0, calc.sumar(2, 3), 0.0001);
    }

    @Test
    public void testResta() {
        assertEquals(1.0, calc.restar(3, 2), 0.0001);
    }

    @Test
    public void testMultiplicacion() {
        assertEquals(6.0, calc.multiplicar(2, 3), 0.0001);
    }

    @Test
    public void testDivision() {
        assertEquals(2.0, calc.dividir(4, 2), 0.0001);
    }

    @Test(expected = ArithmeticException.class)
    public void testDivisionPorCero() {
        calc.dividir(5, 0);
    }

}