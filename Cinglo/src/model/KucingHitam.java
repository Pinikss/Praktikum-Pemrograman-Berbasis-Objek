package model;

import java.awt.Color;

public class KucingHitam extends Kucing {
    public KucingHitam(double posisiX, double posisiY) {
        super("Kucing Hitam", posisiX, posisiY, 1.45, 55.0, "/images/kucing_hitam.png");
    }

    @Override
    public void gunakanKemampuanKhusus() {
        this.vx *= 1.5;
        this.vy *= 0.8;
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(45, 45, 45);
    }
}