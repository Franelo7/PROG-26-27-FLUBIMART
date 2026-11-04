package ud2.examen.flubimart;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.InputMismatchException;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

/**
 * @author Fran
 *         SubidaAlquiler
 */
public class SubidaAlquiler {
    static final double SUBIDA_ANUAL = 2;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.print("Introduce el valor de la renta actual: ");
        double rentaActual = solicitar();
        System.out.print("Introduce el precio máximo de referencia: ");
        double precioMaximoReferencia = solicitar();

        double subida = subidaAlquiler(rentaActual, precioMaximoReferencia);
        System.out.printf(
                "El alquiler va a subir %.2f euros, el precio total de la renta mensual va a ser de %.2f euros",
                subida, subida + rentaActual);

    }

    static double subidaAlquiler(double rentaActual, double precioMaximoReferencia) {
        if (rentaActual <= 0 || precioMaximoReferencia <= 0) {
            return 0;
        }
        double precioSubida = rentaActual + rentaActual * SUBIDA_ANUAL / 100;
        if (precioMaximoReferencia > rentaActual && precioSubida <= precioMaximoReferencia) {
            return rentaActual * SUBIDA_ANUAL / 100;
        } else if (precioMaximoReferencia > rentaActual && precioSubida > precioMaximoReferencia) {
            return precioMaximoReferencia - rentaActual;
        }

        return 0;
    }

    static double solicitar() {
        double n = 0;
        boolean esCorrecto = true;
        while (esCorrecto) {
            try {
                n = sc.nextDouble();
                esCorrecto = false;
                return n;

            } catch (InputMismatchException e) {
                System.out.print("Valor no válido \nVuelve a intentarlo añandiendo un valor correcto: ");
                esCorrecto = true;
                sc.nextLine();
            }
        }
        return 0;
    }

    @Test
    void rentaNegativaDevuelveCero() {
        assertEquals(0.0, subidaAlquiler(-100.0, 500.0));
    }

    @Test
    void precioReferenciaNegativoDevuelveCero() {
        assertEquals(0.0, subidaAlquiler(500.0, -100.0));
    }

    @Test
    void ambosNegativosDevuelveCero() {
        assertEquals(0.0, subidaAlquiler(-1.0, -1.0));
    }

    @Test
    void rentaSuperiorAPrecioReferenciaNoSube() {
        // renta 600 > referencia 500 → subida 0
        assertEquals(0.0, subidaAlquiler(600.0, 500.0));
    }

    @Test
    void rentaIgualAPrecioReferenciaNoSube() {
        // renta == referencia → subida 0
        assertEquals(0.0, subidaAlquiler(500.0, 500.0));
    }

    @Test
    void rentaInferiorSubidaLimitadaAl2PorCiento() {
        // renta 400, referencia 500 → 2% de 400 = 8 < 100 (margen hasta referencia)
        assertEquals(8.0, subidaAlquiler(400.0, 500.0), 0.0001);
    }

    @Test
    void rentaInferiorSubidaLimitadaPorPrecioReferencia() {
        // renta 495, referencia 500 → 2% de 495 = 9.9, pero margen hasta referencia = 5
        // La subida máxima es 5 (no puede superar la referencia)
        assertEquals(5.0, subidaAlquiler(495.0, 500.0), 0.0001);
    }

    @Test
    void rentaMuyInferiorSubidaEsEl2PorCiento() {
        // renta 100, referencia 10000 → 2% de 100 = 2
        assertEquals(2.0, subidaAlquiler(100.0, 10000.0), 0.0001);
    }

    @Test
    void rentaCeroDevuelveCero() {
        // 2% de 0 = 0, no supera referencia
        assertEquals(0.0, subidaAlquiler(0.0, 500.0), 0.0001);
    }

}
