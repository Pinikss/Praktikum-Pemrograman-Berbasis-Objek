package model;

import java.awt.Color;
import java.awt.Graphics;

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
    
    public void gambar(Graphics g) {
        int ukuran = 50;
        int drawX = (int) posisiX - ukuran / 2;
        int drawY = (int) posisiY - ukuran / 2;

        if (sprite != null) {
            g.drawImage(sprite, drawX, drawY, ukuran, ukuran, null);
        } else {
            g.setColor(getWarnaFallback());
            g.fillOval(drawX, drawY, ukuran, ukuran);
            g.setColor(Color.BLACK);
            g.drawOval(drawX, drawY, ukuran, ukuran);
        }
    }
}