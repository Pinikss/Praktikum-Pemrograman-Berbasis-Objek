package model;

import java.awt.Color;
import java.awt.Graphics;

public abstract class ObjekPenghancur extends KarakterPermainan {
    protected double dayaTahan;
    protected int nilaiPoin;
    protected boolean hancur = false;
    protected boolean poinSudahDihitung = false;

    public ObjekPenghancur(String nama, double posisiX, double posisiY, double dayaTahan, int nilaiPoin, String resourcePath) {
        super(nama, posisiX, posisiY, resourcePath);
        this.dayaTahan = dayaTahan;
        this.nilaiPoin = nilaiPoin;
    }

    public abstract void terimaKerusakan(double kerusakan);

    public void hancurkan() {
        this.dayaTahan = 0;
        this.hancur = true;
    }

    @Override
    public void bergerak() {
        // Objek diam kecuali terdorong/jatuh sesuai implementasi lanjutan
    }

    @Override
    public void gambar(Graphics g) {
        if (hancur) {
            return;
        }

        int lebar = 40;
        int tinggi = 40;
        int drawX = (int) posisiX - lebar / 2;
        int drawY = (int) posisiY - tinggi / 2;

        if (sprite != null) {
            g.drawImage(sprite, drawX, drawY, lebar, tinggi, null);
        } else {
            g.setColor(getWarnaFallback());
            g.fillRect(drawX, drawY, lebar, tinggi);
            g.setColor(Color.DARK_GRAY);
            g.drawRect(drawX, drawY, lebar, tinggi);
        }
    }

    protected Color getWarnaFallback() {
        return Color.GRAY;
    }

    public double getDayaTahan() {
        return dayaTahan;
    }

    public int getNilaiPoin() {
        return nilaiPoin;
    }

    public boolean isHancur() {
        return hancur;
    }

    public boolean isPoinSudahDihitung() {
        return poinSudahDihitung;
    }

    public void setPoinSudahDihitung(boolean poinSudahDihitung) {
        this.poinSudahDihitung = poinSudahDihitung;
    }
}