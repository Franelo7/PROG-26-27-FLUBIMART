package ud3.ejercicios.matrices;

import java.util.Random;

public class Matrices {
    public static void main(String[] args) {
        int t[][] = matrizAleatoria(5, 5, 0, 10);
        imprimirMatriz(t);
        System.out.println("Diagonal Principal");
        imprimirDiagonalPrincipal(t);
        System.out.println("Diagonal Inversa");
        imprimirDiagonalInversa(t);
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
