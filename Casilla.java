public class Casilla {
    private final String emoji;
    private boolean emparejada;
    private boolean descubierta;

    public Casilla(String emoji) {
        this.emoji = emoji;
        this.emparejada = false;
        this.descubierta = false;
    }

    public String getEmoji() { return emoji; }
    public boolean isEmparejada() { return emparejada; }
    public boolean isDescubierta() { return descubierta; }

    public void revelar() {
        if (emparejada) throw new IllegalStateException("La casilla ya está emparejada.");
        if (descubierta) throw new IllegalStateException("La casilla ya está descubierta.");
        descubierta = true;
    }

    public void ocultar() {
        if (!emparejada) {
            descubierta = false;
        }
    }

    public void marcarEmparejada() {
        emparejada = true;
        descubierta = true;
    }
}
