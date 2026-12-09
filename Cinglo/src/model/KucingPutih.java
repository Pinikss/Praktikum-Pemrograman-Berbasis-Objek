package model;

import java.awt.Color;

public class KucingPutih extends Kucing {
    public KucingPutih(double posisiX, double posisiY) {
        super("Kucing Putih", posisiX, posisiY, 1.1, 45.0, "/images/kucing_putih.png");
    }

    @Override
    public void gunakanKemampuanKhusus() {
        this.vy = -Math.abs(this.vy) - 6.0;
        this.vx *= 1.15;
    }

    @Override
    protected Color getWarnaFallback() {
        return Color.WHITE;
    }
}