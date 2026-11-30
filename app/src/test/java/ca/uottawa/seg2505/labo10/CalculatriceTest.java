package ca.uottawa.seg2505.labo10;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalculatriceTest {

    private final Calculatrice calc = new Calculatrice();

    @Test
    public void additionner() {
        assertEquals(5, calc.additionner(2, 3));
    }

    @Test
    public void soustraire() {
        assertEquals(-1, calc.soustraire(2, 3));
    }

    @Test
    public void multiplier() {
        assertEquals(12, calc.multiplier(3, 4));
    }

    @Test
    public void diviser() {
        assertEquals(4, calc.diviser(12, 3));
    }

    @Test(expected = ArithmeticException.class)
    public void diviserParZero() {
        calc.diviser(1, 0);
    }
}
