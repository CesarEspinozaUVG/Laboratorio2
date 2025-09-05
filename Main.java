import java.util.*;

public class Main {
    private static List<String> emojisBase() {
        final String RED = "\u001B[31m";
        final String RESET = "\u001B[0m";
        return Arrays.asList(
                RED + "A" + RESET, RED + "B" + RESET, RED + "C" + RESET, RED + "D" + RESET,
                RED + "E" + RESET, RED + "F" + RESET, RED + "G" + RESET, RED + "H" + RESET,
                RED + "I" + RESET, RED + "J" + RESET, RED + "K" + RESET, RED + "L" + RESET,
                RED + "M" + RESET, RED + "N" + RESET, RED + "O" + RESET, RED + "P" + RESET,
                RED + "Q" + RESET, RED + "R" + RESET, RED + "S" + RESET, RED + "T" + RESET,
                RED + "U" + RESET, RED + "V" + RESET, RED + "W" + RESET, RED + "X" + RESET);
    }

    private static int leerEntero(Scanner in, String prompt, int min, int max) {
        Integer val = null;
        while (val == null) {
            System.out.print(prompt);
            String linea = in.nextLine().trim();
            try {
                int n = Integer.parseInt(linea);
                if (n < min || n > max) {
                    System.out.println("Debe estar entre " + min + " y " + max + ".");
                } else {
                    val = n;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número válido.");
            }
        }
        return val;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("=== MEMORIA (6x6) — Consola ===");

        System.out.print("Nombre Jugador 1: ");
        String n1 = in.nextLine().trim();
        System.out.print("Nombre Jugador 2: ");
        String n2 = in.nextLine().trim();

        // Los primeros 18 emojis se usan para formar 18 pares
        List<String> emojis = emojisBase();

        Juego juego = new Juego(n1, n2, emojis);

        while (!juego.terminado()) {
            System.out.println("\nTablero:");
            System.out.println(juego.tablero());
            System.out.println("Turno de: " + juego.enTurno().getNombre());

            int r1 = leerEntero(in, "Fila 1 (0-5): ", 0, 5);
            int c1 = leerEntero(in, "Col  1 (0-5): ", 0, 5);
            try {
                juego.seleccionar(r1, c1);
            } catch (Exception e) {
                System.out.println("Jugada inválida: " + e.getMessage());
                continue;
            }

            System.out.println(juego.tablero());

            int r2 = leerEntero(in, "Fila 2 (0-5): ", 0, 5);
            int c2 = leerEntero(in, "Col  2 (0-5): ", 0, 5);
            try {
                juego.seleccionar(r2, c2);
            } catch (Exception e) {
                System.out.println("Jugada inválida: " + e.getMessage());
                continue;
            }

            if (juego.hayPendiente()) {
                System.out.println("\nNo coinciden. Vista temporal:");
                System.out.println(juego.vistaTemporal());
                System.out.println("(ENTER para continuar y ocultar)");
                in.nextLine();
                juego.ocultarFallidasYPasarTurno();
            } else {
                System.out.println("¡Pareja! El turno continúa.");
            }
        }

        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("%s — Descubiertas:%d  Acertadas:%d\n",
            juego.getJ1().getNombre(), juego.getJ1().getCasillasDescubiertas(), juego.getJ1().getCasillasAcertadas());
        System.out.printf("%s — Descubiertas:%d  Acertadas:%d\n",
            juego.getJ2().getNombre(), juego.getJ2().getCasillasDescubiertas(), juego.getJ2().getCasillasAcertadas());
        System.out.println("GG.");
    }
}
