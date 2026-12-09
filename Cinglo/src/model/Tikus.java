package model;

import java.awt.Color;
import java.awt.Graphics;

public class Tikus extends ObjekPenghancur {
    public Tikus(double posisiX, double posisiY) {
        super("Tikus", posisiX, posisiY, 35.0, 500, "/images/tikus.png");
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
    public void gambar(Graphics g) {
        if (hancur) {
            return;
        }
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

    @Override
    protected Color getWarnaFallback() {
        return new Color(150, 150, 165);
    }
}