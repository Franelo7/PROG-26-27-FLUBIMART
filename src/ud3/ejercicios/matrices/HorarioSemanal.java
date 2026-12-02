package ud3.ejercicios.matrices;

import java.time.Duration;
import java.time.LocalTime;

public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime horario[][] = {
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0)
                },
                {
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                }
        };
    }

    public static void informeSemanal(LocalTime[][] horario) {
        Duration hTrabajadasDia;
        double hTrabajadasSemana = 0;
        double diaMasHorasTrabajadas = 0;
        double diaMasTardeTrabajadas = 0;
        for (int i = 0; i < horario.length; i++) {
            LocalTime hEntrada = horario[i][0];
            LocalTime hSalida = horario[i][1];
            hTrabajadasDia = Duration.between(hEntrada, hSalida);
            String dia = switch (i) {
                case 0 -> {
                    yield "Lunes";
                }
                default -> {
                    System.out.println("a");
                    yield "a";
                }
            };
            System.out.println("Horas trabajas el día " + i + 1);
        }
    }
}
