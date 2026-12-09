package model;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Kucing extends KarakterPermainan implements KemampuanKhusus {
    protected double kecepatan;
    protected double kekuatanBenturan;
    protected double vx = 0;
    protected double vy = 0;
    protected boolean sedangTerbang = false;
    protected boolean skillAktif = false;

    public Kucing(String nama, double posisiX, double posisiY, double kecepatan, double kekuatanBenturan, String resourcePath) {
        super(nama, posisiX, posisiY, resourcePath);
        this.kecepatan = kecepatan;
        this.kekuatanBenturan = kekuatanBenturan;
    }

    public void lontarkan(double kekuatan, double sudut) {
        double radian = Math.toRadians(sudut);
        double laju = kekuatan * kecepatan;
        this.vx = laju * Math.cos(radian);
        this.vy = -laju * Math.sin(radian); // Y negatif = ke atas pada layar Swing
        this.sedangTerbang = true;
        this.skillAktif = false;
    }

    public abstract void gunakanKemampuanKhusus();

    @Override
    public void gunakanKemampuan() {
        if (sedangTerbang && !skillAktif) {
            skillAktif = true;
            gunakanKemampuanKhusus();
        }
    }

    @Override
    public void bergerak() {
        if (sedangTerbang) {
            posisiX += vx;
            posisiY += vy;
            vy += 0.35; // gravitasi sederhana
        }
    }

    @Override
    public void gambar(Graphics g) {
        int ukuran = 40;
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

    protected Color getWarnaFallback() {
        return Color.ORANGE;
    }

    public double getKekuatanBenturan() {
        return kekuatanBenturan;
    }

    public boolean isSedangTerbang() {
        return sedangTerbang;
    }

    public void setSedangTerbang(boolean sedangTerbang) {
        this.sedangTerbang = sedangTerbang;
    }
    
    public double getKecepatan() {
        return kecepatan;
    }
}