package model;

import java.awt.Color;

public class KucingBerat extends Kucing {
    public KucingBerat(double posisiX, double posisiY) {
        super("Kucing Berat", posisiX, posisiY, 0.85, 95.0, "/images/kucing_berat.png");
    }

    @Override
    public void gunakanKemampuanKhusus() {
        this.vy += 8.0;
        this.kekuatanBenturan *= 1.4;
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(90, 105, 125);
    }
}