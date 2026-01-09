package h2;

public class Spielbrett {
    private Feld[][] brett;
    private int dim;

    public void setBrett() {
        this.brett = brett;
    }

    public Feld[][] getBrett() {
        return brett;
    }

    public Spielbrett(int dim) {
        brett = new Feld[dim][dim];

    }
}
