package model;

import java.awt.Color;

public class KucingOranye extends Kucing {
    public KucingOranye(double posisiX, double posisiY) {
        super("Kucing Oranye", posisiX, posisiY, 1.0, 50.0, "/images/kucing_oranye.png");
    }

    @Override
    public void gunakanKemampuanKhusus() {
        
    }

    @Override
    protected Color getWarnaFallback() {
        return new Color(255, 140, 0);
    }
}