package ud3.ejercicios.matrices;

import java.time.Duration;
import java.time.LocalTime;

/**
 * @author Fran
 *         HorarioSemanal
 */

public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime horario[][] = {
                {
                        LocalTime.of(9, 0),
                        LocalTime.of(7, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0),
                        LocalTime.of(9, 0)
                },
                {
                        LocalTime.of(19, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                        LocalTime.of(18, 0),
                }
        };
        informeHorarioSemanal(horario);

    }

    public static void informeHorarioSemanal(LocalTime[][] horario) {
        Duration hTrabajadasDia;
        double hTrabajadasSemana = 0;
        String diaMasHorasTrabajadas = "";
        double hAux = -1;
        LocalTime auxHoraSalida = LocalTime.MIN;
        String diaMasTardeTrabajadas = "";
        System.out.println("================ Tiempo de trabajo de cada día ================");
        for (int i = 0; i < horario[0].length && i < horario[1].length; i++) {
            String dia = switch (i) {
                case 0 -> {
                    yield "lunes ";
                }
                case 1 -> {
                    yield "martes ";
                }
                case 2 -> {
                    yield "miércoles ";
                }
                case 3 -> {
                    yield "jueves ";
                }
                case 4 -> {
                    yield "viernes ";
                }
                default -> {
                    System.out.println("Error");
                    yield "Error";
                }
            };

            LocalTime hEntrada = horario[0][i];
            LocalTime hSalida = horario[1][i];

            hTrabajadasDia = Duration.between(hEntrada, hSalida);
            hTrabajadasSemana += hTrabajadasDia.toMinutes() / 60.0;

            if (hAux < hTrabajadasDia.toMinutes()) {
                hAux = hTrabajadasDia.toMinutes();
                diaMasHorasTrabajadas = dia;
            }

            if (auxHoraSalida.getHour() == 0 && auxHoraSalida.getMinute() == 0) {
                auxHoraSalida = hSalida;
                diaMasTardeTrabajadas = dia;
            }
            if (hSalida.isAfter(auxHoraSalida)) {
                auxHoraSalida = hSalida;
                diaMasTardeTrabajadas = dia;
            }
            System.out.println("Los " + dia + "has trabajado " + hTrabajadasDia.toMinutes() / 60 + " horas");

        }
        System.out.println("================ Total de de tiempo trabajado en la semana ================");
        System.out.println(hTrabajadasSemana + " horas");
        System.out.println("================ Día que más ha trabajado ================");
        System.out.println(diaMasHorasTrabajadas.toUpperCase());
        System.out.println("================ Día que ha salido más tarde de trabajar ================");
        System.out.println(diaMasTardeTrabajadas.toUpperCase());
    }

}
