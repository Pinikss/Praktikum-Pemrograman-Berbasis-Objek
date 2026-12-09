package game;

public class PengelolaSkor {
    private int skor;

    public PengelolaSkor() {
        this.skor = 0;
    }

    public void tambahSkor(int nilai) {
        this.skor += nilai;
    }

    public int ambilSkor() {
        return this.skor;
    }

    public void resetSkor() {
        this.skor = 0;
    }
}