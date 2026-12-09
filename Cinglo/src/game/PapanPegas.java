package game;

import model.Kucing;

public class PapanPegas {
    private double kekuatan;
    private double sudut;

    public PapanPegas() {
        this.kekuatan = 12.0;
        this.sudut = 45.0;
    }

    public void aturKekuatan(double kekuatan) {
        this.kekuatan = Math.max(2.0, Math.min(25.0, kekuatan));
    }

    public void aturSudut(double sudut) {
        this.sudut = Math.max(5.0, Math.min(85.0, sudut));
    }

    public void lontarkan(Kucing kucing) {
        if (kucing != null) {
            kucing.lontarkan(this.kekuatan, this.sudut);
        }
    }

    public double getKekuatan() {
        return kekuatan;
    }

    public double getSudut() {
        return sudut;
    }
}