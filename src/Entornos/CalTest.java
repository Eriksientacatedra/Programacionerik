package Entornos;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CalTest {

    @Test
    public void testSumar() {
        assertEquals(15, Cal.sumar(10, 5));
        assertEquals(-5, Cal.sumar(-10, 5));
        assertEquals(0, Cal.sumar(0, 0));
    }

    @Test
    public void testRestar() {
        assertEquals(5, Cal.restar(10, 5));
        assertEquals(-5, Cal.restar(5, 10));
        assertEquals(0, Cal.restar(10, 10));
    }

    @Test
    public void testMultiplicar() {
        assertEquals(50, Cal.multiplicar(10, 5));
        assertEquals(-50, Cal.multiplicar(-10, 5));
        assertEquals(0, Cal.multiplicar(10, 0));
    }

    @Test
    public void testDividir() {
        assertEquals(2, Cal.dividir(10, 5));
        assertEquals(-2, Cal.dividir(-10, 5));
        assertEquals(3, Cal.dividir(7, 2));
    }

    @Test
    public void testEsPar() {
        assertTrue(Cal.esPar(8));
        assertFalse(Cal.esPar(7));
        assertTrue(Cal.esPar(0));
        assertTrue(Cal.esPar(-4));
    }
}


