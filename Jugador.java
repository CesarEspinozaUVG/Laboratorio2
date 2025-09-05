public class Jugador {
    private final String nombre;
    private int casillasDescubiertas;
    private int casillasAcertadas;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre.trim();
        this.casillasDescubiertas = 0;
        this.casillasAcertadas = 0;
    }

    public String getNombre() { return nombre; }
    public int getCasillasDescubiertas() { return casillasDescubiertas; }
    public int getCasillasAcertadas() { return casillasAcertadas; }

    public void sumarDescubierta() { casillasDescubiertas++; }
    public void sumarAciertoDePareja() { casillasAcertadas += 2; }

    public void reiniciarEstadisticas() {
        this.casillasDescubiertas = 0;
        this.casillasAcertadas = 0;
    }
}
