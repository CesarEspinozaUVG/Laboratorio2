import java.util.*;

public class Juego {
    private final Grid grid;
    private final Jugador j1;
    private final Jugador j2;
    private int turno;            // 0 -> j1, 1 -> j2
    private int[] primeraSel;     // {r,c}
    private int[] ultimaFalla;    // {r1,c1,r2,c2}

    public Juego(String n1, String n2, List<String> emojis) {
        this.j1 = new Jugador(n1);
        this.j2 = new Jugador(n2);
        this.grid = new Grid(emojis);
        this.turno = 0;
        this.primeraSel = null;
        this.ultimaFalla = null;
    }

    public Jugador enTurno() { return turno == 0 ? j1 : j2; }
    public Jugador getJ1() { return j1; }
    public Jugador getJ2() { return j2; }

    public String tablero() { return grid.vistaPublica(); }

    public String vistaTemporal() {
        if (ultimaFalla == null) return grid.vistaPublica();
        return grid.vistaReveladaTemporal(ultimaFalla[0], ultimaFalla[1], ultimaFalla[2], ultimaFalla[3]);
    }

    public boolean terminado() { return grid.terminado(); }

    public boolean hayPendiente() { return ultimaFalla != null; }

    public void seleccionar(int r, int c) {
        if (hayPendiente()) throw new IllegalStateException("Oculta el último par fallido antes de continuar.");
        if (!grid.dentroDeRango(r, c)) throw new IllegalArgumentException("Fuera de rango");

        grid.revelar(r, c);
        enTurno().sumarDescubierta();

        if (primeraSel == null) {
            primeraSel = new int[]{r, c};
        } else {
            int r1 = primeraSel[0], c1 = primeraSel[1];
            if (r1 == r && c1 == c) throw new IllegalArgumentException("No puedes seleccionar la misma casilla dos veces.");
            if (grid.sonIguales(r1, c1, r, c)) {
                grid.fijarEmparejadas(r1, c1, r, c);
                enTurno().sumarAciertoDePareja(); // +2 casillas acertadas
                // turno se mantiene
            } else {
                ultimaFalla = new int[]{r1, c1, r, c};
            }
            primeraSel = null;
        }
    }

    public void ocultarFallidasYPasarTurno() {
        if (ultimaFalla == null) return;
        grid.ocultar(ultimaFalla[0], ultimaFalla[1], ultimaFalla[2], ultimaFalla[3]);
        ultimaFalla = null;
        turno = 1 - turno;
    }
}
