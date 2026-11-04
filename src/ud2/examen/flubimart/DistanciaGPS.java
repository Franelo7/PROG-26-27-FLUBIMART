package ud2.examen.flubimart;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * @author Fran
 *         DistanciaGPS
 */
public class DistanciaGPS {
    static final double R = 6371000;

    public static void main(String[] args) {
    }

    static double distancia(double lat1, double lon1, double lat2, double lon2) {
        float lat1Radianes = (float) Math.toRadians(lat1);
        float lat2Radianes = (float) Math.toRadians(lat2);
        float difLatRadianes = (float) Math.abs(lat1Radianes - lat2Radianes);
        float diflonRadianes = (float) Math.abs(Math.toRadians(lon1) - Math.toRadians(lon2));
        float a = (float) (Math.pow(Math.sin(difLatRadianes / 2), 2)
                + Math.cos(lat1Radianes) * Math.cos(lat1Radianes) * Math.pow(Math.sin(diflonRadianes / 2), 2));

        float c = (float) ((float) 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a)));
        double d = R * c / 1000;
        return d;
    }

    @Test
    void mismoPuntoDistanciaCero() {
        assertEquals(0.0, distancia(42.3897, -8.7099, 42.3897, -8.7099), 0.0001);
    }

    @Test
    void iesChanDoMonteAPontevedra() {
        // IES Chan do Monte (Marín) → centro de Pontevedra, ≈ 6.3 km
        assertEquals(7.10, distancia(42.3897, -8.7099, 42.4310, -8.6440), 0.1);
    }

    @Test
    void iesChanDoMonteAMarinCentro() {
        // IES Chan do Monte → centro de Marín, ≈ 1.2 km
        assertEquals(0.82, distancia(42.3897, -8.7099, 42.3930, -8.7010), 0.1);
    }

    @Test
    void pontevedraAMarin() {
        // Centro de Pontevedra → centro de Marín, ≈ 7.0 km
        assertEquals(6.30, distancia(42.4310, -8.6440, 42.3930, -8.7010), 0.5);
    }

    @Test
    void simetriaIdaYVuelta() {
        assertEquals(
                distancia(42.3897, -8.7099, 42.4310, -8.6440),
                distancia(42.4310, -8.6440, 42.3897, -8.7099),
                0.01);
    }
}
