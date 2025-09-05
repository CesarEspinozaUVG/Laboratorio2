import java.util.*;

public class Grid {
    private final Casilla[][] celdas;
    private final int filas = 6;
    private final int columnas = 6;
    private int parejasRestantes = 18;

    public Grid(List<String> emojisDisponibles) {
        if (emojisDisponibles == null) throw new IllegalArgumentException("Lista de emojis nula.");
        if (emojisDisponibles.size() < parejasRestantes) {
            throw new IllegalArgumentException("Se requieren al menos " + parejasRestantes + " emojis distintos.");
        }
        this.celdas = new Casilla[filas][columnas];
        inicializar(emojisDisponibles);
    }

    private void inicializar(List<String> emojisDisponibles) {
        // Toma 18 emojis y pares
        List<String> pool = new ArrayList<>();
        for (int i = 0; i < parejasRestantes; i++) {
            String e = emojisDisponibles.get(i);
            pool.add(e);
            pool.add(e);
        }
        Collections.shuffle(pool, new Random());
        Iterator<String> it = pool.iterator();
        for (int r = 0; r < filas; r++) {
            for (int c = 0; c < columnas; c++) {
                celdas[r][c] = new Casilla(it.next());
            }
        }
    }

    public boolean dentroDeRango(int r, int c) {
        return r >= 0 && r < filas && c >= 0 && c < columnas;
    }

    public Casilla ver(int r, int c) {
        if (!dentroDeRango(r, c)) throw new IndexOutOfBoundsException("Coordenadas fuera de rango");
        return celdas[r][c];
    }

    public void revelar(int r, int c) {
        ver(r, c).revelar();
    }

    public void ocultar(int r1, int c1, int r2, int c2) {
        ver(r1, c1).ocultar();
        ver(r2, c2).ocultar();
    }

    public boolean sonIguales(int r1, int c1, int r2, int c2) {
        return ver(r1, c1).getEmoji().equals(ver(r2, c2).getEmoji());
    }

    public void fijarEmparejadas(int r1, int c1, int r2, int c2) {
        ver(r1, c1).marcarEmparejada();
        ver(r2, c2).marcarEmparejada();
        parejasRestantes--;
    }

    public boolean terminado() {
        return parejasRestantes == 0;
    }

    public String vistaPublica() {
        StringBuilder sb = new StringBuilder();
        sb.append("   ");
        for (int c = 0; c < columnas; c++) sb.append(String.format("%2d ", c));
        sb.append("\n");
        for (int r = 0; r < filas; r++) {
            sb.append(String.format("%2d ", r));
            for (int c = 0; c < columnas; c++) {
                Casilla f = celdas[r][c];
                String v = (f.isEmparejada() || f.isDescubierta()) ? f.getEmoji() : "x";
                sb.append(String.format(" %s ", v));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String vistaReveladaTemporal(int r1, int c1, int r2, int c2) {
        StringBuilder sb = new StringBuilder();
        sb.append("   ");
        for (int c = 0; c < columnas; c++) sb.append(String.format("%2d ", c));
        sb.append("\n");
        for (int r = 0; r < filas; r++) {
            sb.append(String.format("%2d ", r));
            for (int c = 0; c < columnas; c++) {
                Casilla f = celdas[r][c];
                boolean mostrar = f.isEmparejada() || f.isDescubierta() || (r == r1 && c == c1) || (r == r2 && c == c2);
                String v = mostrar ? f.getEmoji() : "x";
                sb.append(String.format(" %s ", v));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
