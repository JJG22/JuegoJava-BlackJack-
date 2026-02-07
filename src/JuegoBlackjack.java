import java.util.Scanner;

public class JuegoBlackjack {
    private static int partidasJugadas = 0;
    private static int partidasGanadas = 0;
    private static int partidasPerdidas = 0;
    private static int partidasEmpatadas = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Jugador jugador = null;
        Dealer dealer = new Dealer();

        boolean salir = false;
        while (!salir) {
            imprimirMenu();
            String opcion = scanner.nextLine().trim();

            if ("1".equals(opcion)) {
                if (jugador == null) {
                    System.out.print("Ingresa tu nombre: ");
                    String nombre = scanner.nextLine().trim();
                    if (nombre.isEmpty()) {
                        nombre = "Jugador";
                    }
                    jugador = new Jugador(nombre);
                }
                jugarRonda(scanner, jugador, dealer);
            } else if ("2".equals(opcion)) {
                imprimirReglas();
            } else if ("3".equals(opcion)) {
                imprimirEstadisticas();
            } else if ("4".equals(opcion)) {
                salir = true;
                System.out.println("Gracias por jugar. Hasta luego.");
            } else {
                System.out.println("Opcion no valida. Intenta nuevamente.");
            }
        }
    }

    private static void imprimirMenu() {
        System.out.println("==================================================");
        System.out.println("||              BLACKJACK 21 (JAVA)             ||");
        System.out.println("==================================================");
        System.out.println("|| 1. Jugar nueva ronda                          ||");
        System.out.println("|| 2. Ver reglas rapidas                         ||");
        System.out.println("|| 3. Ver estadisticas                           ||");
        System.out.println("|| 4. Salir                                      ||");
        System.out.println("==================================================");
        System.out.print("Selecciona una opcion (1-4): ");
    }

    private static void imprimirReglas() {
        System.out.println();
        System.out.println("REGLAS RAPIDAS:");
        System.out.println("- El objetivo es acercarse a 21 sin pasarse.");
        System.out.println("- J, Q, K valen 10. El As vale 11 o 1.");
        System.out.println("- El dealer pide cartas hasta tener 17 o mas.");
        System.out.println("- Si te pasas de 21, pierdes automaticamente.");
        System.out.println();
    }

    private static void imprimirEstadisticas() {
        System.out.println();
        System.out.println("ESTADISTICAS:");
        System.out.println("Partidas jugadas:   " + partidasJugadas);
        System.out.println("Partidas ganadas:   " + partidasGanadas);
        System.out.println("Partidas perdidas:  " + partidasPerdidas);
        System.out.println("Partidas empatadas: " + partidasEmpatadas);
        System.out.println();
    }

    private static void jugarRonda(Scanner scanner, Jugador jugador, Dealer dealer) {
        Mazo mazo = new Mazo();
        mazo.barajar();
        jugador.limpiarMano();
        dealer.limpiarMano();

        jugador.recibirCarta(mazo.repartirCarta());
        dealer.recibirCarta(mazo.repartirCarta());
        jugador.recibirCarta(mazo.repartirCarta());
        dealer.recibirCarta(mazo.repartirCarta());

        System.out.println();
        System.out.println("---- INICIO DE RONDA ----");
        mostrarEstadoInicial(jugador, dealer);

        boolean jugadorSePlanta = false;
        boolean jugadorSePasa = false;

        while (!jugadorSePlanta) {
            int puntajeJugador = jugador.calcularPuntaje();
            if (puntajeJugador > 21) {
                jugadorSePasa = true;
                break;
            }

            System.out.print("Turno de " + jugador.getNombre() + " (1=Pedir carta, 2=Plantarse): ");
            String opcion = scanner.nextLine().trim();
            if ("1".equals(opcion)) {
                jugador.recibirCarta(mazo.repartirCarta());
                System.out.println("Tu mano: " + jugador + " (Puntaje: " + jugador.calcularPuntaje() + ")");
            } else if ("2".equals(opcion)) {
                jugadorSePlanta = true;
            } else {
                System.out.println("Opcion no valida. Intenta nuevamente.");
            }
        }

        if (!jugadorSePasa) {
            System.out.println();
            System.out.println("Turno del dealer...");
            System.out.println("Mano del dealer: " + dealer + " (Puntaje: " + dealer.calcularPuntaje() + ")");
            while (dealer.calcularPuntaje() < 17) {
                dealer.recibirCarta(mazo.repartirCarta());
                System.out.println("Dealer pide carta: " + dealer + " (Puntaje: " + dealer.calcularPuntaje() + ")");
            }
        }

        mostrarResultadoFinal(jugador, dealer, jugadorSePasa);
    }

    private static void mostrarEstadoInicial(Jugador jugador, Dealer dealer) {
        System.out.println(jugador.getNombre() + ": " + jugador + " (Puntaje: " + jugador.calcularPuntaje() + ")");
        System.out.println("Dealer: " + dealer.getMano().get(0) + ", [OCULTA]");
        System.out.println();
    }

    private static void mostrarResultadoFinal(Jugador jugador, Dealer dealer, boolean jugadorSePasa) {
        partidasJugadas++;
        int puntajeJugador = jugador.calcularPuntaje();
        int puntajeDealer = dealer.calcularPuntaje();

        System.out.println();
        System.out.println("---- RESUMEN FINAL ----");
        System.out.println(jugador.getNombre() + ": " + jugador + " (Puntaje: " + puntajeJugador + ")");
        System.out.println("Dealer: " + dealer + " (Puntaje: " + puntajeDealer + ")");

        if (jugadorSePasa) {
            System.out.println("Resultado: Pierdes (te pasaste de 21).");
            partidasPerdidas++;
            return;
        }

        if (puntajeDealer > 21) {
            System.out.println("Resultado: Ganas (dealer se paso).");
            partidasGanadas++;
        } else if (puntajeJugador > puntajeDealer) {
            System.out.println("Resultado: Ganas.");
            partidasGanadas++;
        } else if (puntajeJugador < puntajeDealer) {
            System.out.println("Resultado: Pierdes.");
            partidasPerdidas++;
        } else {
            System.out.println("Resultado: Empate.");
            partidasEmpatadas++;
        }
        System.out.println("------------------------");
        System.out.println();
    }
}
