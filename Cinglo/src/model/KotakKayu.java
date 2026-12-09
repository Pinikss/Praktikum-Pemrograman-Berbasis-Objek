package model;

import java.awt.Color;

public class KotakKayu extends ObjekPenghancur {
    public KotakKayu(double posisiX, double posisiY) {
        super("Kotak Kayu", posisiX, posisiY, 40.0, 100, "/images/kotak_kayu.png");
    }

    @Override
    public void terimaKerusakan(double kerusakan) {
        if (hancur) return;
        this.dayaTahan -= kerusakan;
        if (this.dayaTahan <= 0) {
            hancurkan();
        }
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(166, 110, 56);
    }
}