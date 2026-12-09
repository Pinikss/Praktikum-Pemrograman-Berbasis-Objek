package model;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public abstract class KarakterPermainan {
    protected String nama;
    protected double posisiX;
    protected double posisiY;
    protected Image sprite;

    public KarakterPermainan(String nama, double posisiX, double posisiY, String resourcePath) {
        this.nama = nama;
        this.posisiX = posisiX;
        this.posisiY = posisiY;
        muatGambar(resourcePath);
    }

    protected void muatGambar(String resourcePath) {
        if (resourcePath != null && !resourcePath.isEmpty()) {
            URL url = getClass().getResource(resourcePath);
            if (url != null) {
                this.sprite = new ImageIcon(url).getImage();
            }
        }
    }

    public abstract void bergerak();

    public abstract void gambar(Graphics g);

    public String getNama() {
        return nama;
    }

    public double getPosisiX() {
        return posisiX;
    }

    public double getPosisiY() {
        return posisiY;
    }

    public void setPosisi(double x, double y) {
        this.posisiX = x;
        this.posisiY = y;
    }
}