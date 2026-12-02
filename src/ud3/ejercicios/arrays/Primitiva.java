package ud3.ejercicios.arrays;

import java.util.Arrays;
import java.util.Random;

/**
 * @author Fran
 *         Primitiva
 */

public class Primitiva {
    public static void main(String[] args) {
        int[] apuesta = tablaAleatoria(0, 10, 6);
        int[] ganadora = tablaAleatoria(0, 10, 6);
        Arrays.sort(ganadora);
        System.out.println("Ganadora: " + Arrays.toString(ganadora));
        System.out.println("Apuesta: " + Arrays.toString(apuesta));
        System.out.println("Aciertos: " + numAciertos(apuesta, ganadora));

    }

    static int numAciertos(int[] apuesta, int[] ganadora) {
        int acierto = 0;
        for (int i = 0; i < ganadora.length; i++) {
            int busqueda = Arrays.binarySearch(ganadora, apuesta[i]);
            if (busqueda >= 0) {
                acierto++;
            }
        }
        return acierto;
    }

    static int[] tablaAleatoria(int numInicio, int numFin, int longitud) {
        Random rnd = new Random();
        int[] t = new int[longitud];
        for (int i = 0; i < t.length; i++) {
            int random = rnd.nextInt(numInicio, numFin + 1);
            for (int j = 0; j < t.length; j++) {
                while (random == t[j]) {
                    random = rnd.nextInt(numInicio, numFin + 1);
                }

            }
            t[i] = random;
        }
        return t;
    }
}
