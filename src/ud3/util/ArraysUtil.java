package ud3.util;

import java.util.Arrays;
import java.util.Random;

public class ArraysUtil {
    public static void main(String[] args) {
        int array[] = { 5, 4, 3, 3, 3, 2, 1 };
        System.out.println(estaOrdenadoDescendente(array));
    }

    public static int[] arrayAleatorio(int n, int rndInicio, int rndFin) {
        int[] array = new int[n];
        Random rnd = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rnd.nextInt(rndInicio, rndFin + 1);
        }
        return array;
    }

    static void imprimirInverso(int[] numeros) {
        System.out.print("[");
        for (int i = numeros.length - 1; i >= 0; i--) {
            if (i == 0) {
                System.out.print(numeros[i]);
            } else {
                System.out.print(numeros[i] + ", ");
            }
        }
        System.out.println("]");
    }

    static int[] invertirArray(int[] numeros) {
        int array[] = new int[numeros.length];
        int contador = 0;
        for (int i = array.length - 1; i >= 0; i--) {
            array[i] = numeros[contador];
            contador++;
        }
        return array;
    }

    static int[] insertarAlFinal(int[] t, int valor) {
        int array[] = Arrays.copyOf(t, t.length + 1);
        array[array.length - 1] = valor;
        return array;
    }

    static int[] insertarAlInicio(int[] t, int valor) {
        t = Arrays.copyOf(t, t.length + 1);
        System.arraycopy(t, 0, t, 1, t.length - 1);
        t[0] = valor;
        return t;
    }

    static int[] insertarEnPosicion(int[] t, int valor, int pos) {
        int tAux[] = new int[t.length + 1];

        System.arraycopy(t, 0, tAux, 0, pos);
        tAux[pos] = valor;
        System.arraycopy(t, pos, tAux, pos + 1, t.length - pos);

        return tAux;
    }

    static int[] insertarOrdenado(int[] t, int valor) {
        int tAux[] = Arrays.copyOf(t, t.length + 1);
        tAux[tAux.length - 1] = valor;
        Arrays.sort(tAux);
        return tAux;
    }

    static int[] insertarSinRepetir(int[] t, int valor) {
        int comprobador = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] == valor && comprobador < 1) {
                comprobador++;
            }
        }
        if (comprobador > 0) {
            return t;
        } else {
            t = Arrays.copyOf(t, t.length + 1);
            t[t.length - 1] = valor;
            return t;
        }

    }

    static int[] eliminarPorPosicion(int[] t, int pos) {
        int tAux[] = new int[t.length - 1];
        System.arraycopy(t, 0, tAux, 0, pos);
        System.arraycopy(t, pos + 1, tAux, pos, t.length - pos - 1);
        return tAux;

    }

    static int[] eliminarPorValor(int[] t, int valor) {

        for (int i = 0; i < t.length; i++) {
            if (t[i] == valor) {
                t = eliminarPorPosicion(t, i);
                i = t.length;
            }
        }
        return t;
    }

    static boolean estaOrdenado(int[] t) {
        int tCopia[] = Arrays.copyOf(t, t.length);
        int contador = 0;
        Arrays.sort(tCopia);
        for (int i : tCopia) {
            if (tCopia[i - 1] == t[i - 1]) {
                contador++;
            }
        }
        if (contador == t.length) {
            return true;
        }
        return false;
    }

    static boolean estaOrdenadoDescendente(int[] t) {
        int tCopia[] = Arrays.copyOf(t, t.length);
        int contador = 0;
        Arrays.sort(tCopia);
        tCopia = invertirArray(tCopia);
        for (int i = t.length - 1; i >= 0; i--) {
            if (tCopia[i] == t[i]) {
                contador++;
            }
        }
        if (contador == t.length) {
            return true;
        }
        return false;

    }

     static void imprimirDiagonalInversa(int[][] t) {
        for (int i = 0; i < t.length && i < t[0].length; i++) {
            System.out.print(t[i][t[i].length - 1 - i] + " ");
        }
        System.out.println();
    }

    static void imprimirDiagonalPrincipal(int[][] t) {
        for (int i = 0; i < t.length && i < t[0].length; i++) {
            System.out.print(t[i][i] + " ");
        }
        System.out.println();
    }

    static void imprimirMatriz(int t[][]) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.printf("%4d ", t[i][j]);
            }
            System.out.println();
        }

    }

    static int[][] matrizAleatoria(int x, int y, int a, int b) {
        Random rnd = new Random();
        int[][] t = new int[x][y];
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                t[i][j] = rnd.nextInt(a, b + 1);
            }
        }
        return t;
    }
}