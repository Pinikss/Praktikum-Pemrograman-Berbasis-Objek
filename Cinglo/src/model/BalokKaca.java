package model;

import java.awt.Color;

public class BalokKaca extends ObjekPenghancur {
    public BalokKaca(double posisiX, double posisiY) {
        super("Balok Kaca", posisiX, posisiY, 65.0, 200, "/images/balok_kaca.png");
    }

    @Override
    public void terimaKerusakan(double kerusakan) {
        if (hancur) return;
        this.dayaTahan -= (kerusakan * 1.2); // lebih rapuh terhadap benturan
        if (this.dayaTahan <= 0) {
            hancurkan();
        }
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(135, 206, 235);
    }
}