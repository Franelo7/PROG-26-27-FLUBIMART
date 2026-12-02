package ud3.ejercicios.arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * @author Fran && Marco
 *         MontanaRusa
 */

public class MontanaRusa {

    public static void main(String[] args) {
        int[] alturas = { 3, 2, 1, 2, 3 };
        System.out.println(contarPicos(alturas));
    }

    static int contarPicos(int[] alturas) {
        int picos = 0;
        int anterior = 0;
        int siguiente = 0;

        if (alturas[0] > alturas[alturas.length - 1] && alturas[0] > alturas[1]) {
            picos++;
        }

        for (int i = 1; i < alturas.length; i++) {
            anterior = alturas[i - 1];
            if (i >= alturas.length - 1) {
                siguiente = alturas[0];
            } else {
                siguiente = alturas[i + 1];
            }
            if (alturas[i] > anterior && alturas[i] > siguiente) {
                picos++;
            }

        }

        return picos;
    }

    @Test
    void testContarPicos_CasoBase() {
        int[] alturas = { 1, 2, 3, 2, 1 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    void testContarPicos_MultiplesPicos() {
        int[] alturas = { 1, 2, 3, 2, 1, 0, 1, 2, 3, 2, 1 };
        assertEquals(2, contarPicos(alturas));
    }

    @Test
    void testContarPicos_PicoAlFinal() {
        int[] alturas = { 1, 2, 3, 4, 5 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    void testContarPicos_PicoEnInicio() {
        int[] alturas = { 5, 4, 3, 2, 3, 4, 4 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    void testContarPicos_MontañaCircularSinPicos() {
        int[] alturas = { 3, 2, 1, 2, 3 };
        assertEquals(0, contarPicos(alturas));
    }

    @Test
    void testContarPicos_MontañaCircularConVariosPicos() {
        int[] alturas = { 3, 2, 1, 2, 1, 2, 1, 2, 3 };
        assertEquals(2, contarPicos(alturas));
    }

}
