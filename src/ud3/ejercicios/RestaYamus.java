package ud3.ejercicios;

import java.util.Random;
import java.util.Scanner;

public class RestaYamus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Random rnd = new Random();
        int random = 36;
        int anterior = random;

        System.out.println("Num inicial: " + random);

        while (random != 0) {

            System.out.println("Juega un num");
            int num = sc.nextInt();

            int invertido = invertir(num);
        
            if (num < random ) {

                random -= num;
                random += invertido;

            } else if (num > random) {
            
                random -= invertido;
                random += num;

            }
            System.out.println(random);
            anterior = num;
        }
        sc.close();
    }

    static int invertir(int n) {
        int espejo = 0;
        int copia = n;
        while (copia > 0) {
            espejo *= 10;
            espejo += copia % 10;
            copia /= 10;
        }
        return espejo;
    }
}