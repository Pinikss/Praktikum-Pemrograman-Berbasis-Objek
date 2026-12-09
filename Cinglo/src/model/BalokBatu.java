package model;

import java.awt.Color;

public class BalokBatu extends ObjekPenghancur {
    public BalokBatu(double posisiX, double posisiY) {
        super("Balok Batu", posisiX, posisiY, 120.0, 350, "/images/balok_batu.png");
    }

    @Override
    public void terimaKerusakan(double kerusakan) {
        if (hancur) return;
        this.dayaTahan -= (kerusakan * 0.8); // lebih tahan benturan
        if (this.dayaTahan <= 0) {
            hancurkan();
        }
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(128, 128, 128);
    }
}