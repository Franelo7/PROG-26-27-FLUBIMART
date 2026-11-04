package ud2.examen.flubimart;

import java.util.Scanner;

/**
 * @author Fran
 *         Avituallamiento
 */
public class Avituallamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int aux = n;
        int duracion = 0;
        int punto = 0;
        while (n != -1) {
            n = sc.nextInt();

            if (aux == n && n > 0) {
                duracion++;

            } else if (aux != n && aux >= 0 && duracion < 1) {
                punto++;
            }

            aux = n;

        }
        sc.close();
        System.out.println(punto);
        System.out.println(duracion);
    }
}
