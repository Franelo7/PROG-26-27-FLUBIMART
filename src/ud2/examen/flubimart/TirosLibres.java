package ud2.examen.flubimart;

import java.util.Scanner;

/**
 * @author Fran
 *         TirosLibres
 */
public class TirosLibres {
    final static int INTENTOS_MAXIMOS = 20;
    final static int FALLOS_MAXIMOS = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int nLanzamientos = 0;
        int nAnotados = 0;
        int nFallos = 0;
        while (nLanzamientos <= INTENTOS_MAXIMOS && nFallos <= FALLOS_MAXIMOS) {
            int tiro = sc.nextInt();
            if (tiro == 1) {
                nLanzamientos++;
                nAnotados++;
            } else {
                nLanzamientos++;
                nFallos++;
            }
        }
        sc.close();
        double porcentajeAnotados = nAnotados * 100.0 / nLanzamientos;

        if (porcentajeAnotados >= 70) {
            System.out.printf("%d lanzamientos, %d anotados, %.2f%%, supera 70%%", nLanzamientos, nAnotados,
                    porcentajeAnotados);
        } else {
            System.out.printf("%d lanzamientos, %d anotados, %.2f%%, NO supera 70%%", nLanzamientos, nAnotados,
                    porcentajeAnotados);
        }

    }
}
