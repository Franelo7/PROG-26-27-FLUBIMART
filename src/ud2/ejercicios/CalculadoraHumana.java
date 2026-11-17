package ud2.ejercicios;

import java.util.Random;

import ud2.ejercicios.metodos.Primo;

/**
 * @author Fran y Marco
 *         CalculadoraHumana
 */
public class CalculadoraHumana {
    static Random rng = new Random();

    public static void main(String[] args) {
        System.out.println(generarOperacion(generarAleatorio(), generarAleatorio()));
    }

    static int generarAleatorio() {

        int n1 = rng.nextInt(1, 201);
        return n1;
    }

    static String generarOperacion(int n1, int n2) {
        int random = rng.nextInt(1, 5);
        String str = "";
        String operacion = "";
        if (random == 1) {
            operacion = "+";
        } else if (random == 2) {
            operacion = "-";
        } else if (random == 3) {
            operacion = "*";
        } else {
            operacion = "/";

        }

        if (operacion.equals("/")) {
            while (n2 > n1 && Primo.esPrimo(n1) && Primo.esPrimo(n2)) {
                n1 = generarAleatorio();
                n2 = generarAleatorio();
            }
            str = n1 + operacion + n2;

        }
        if (operacion.equals("+")) {
            while (n2 + n1 > 200) {
                n1 = generarAleatorio();
                n2 = generarAleatorio();
            }
            str = n1 + operacion + n2;

        }
        if (operacion.equals("*")) {
            while (n2 * n1 > 200) {
                n1 = generarAleatorio();
                n2 = generarAleatorio();
            }
            str = n1 + operacion + n2;

        }

        if (operacion.equals("-")) {
            while (n1 - n2 < 0) {
                n1 = generarAleatorio();
                n2 = generarAleatorio();
            }
            str = n1 + operacion + n2;

        }

        return str;
    }
}
