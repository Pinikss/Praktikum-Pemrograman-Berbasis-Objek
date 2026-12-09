package game;

import java.util.function.Supplier;

public class PengelolaPermainan {
    private Level levelSaatIni;
    private PengelolaSkor pengelolaSkor;
    private Supplier<Level> pembuatLevelAwal;
    private boolean sedangBerjalan;

    public PengelolaPermainan(Supplier<Level> pembuatLevelAwal) {
        this.pengelolaSkor = new PengelolaSkor();
        this.pembuatLevelAwal = pembuatLevelAwal;
        this.sedangBerjalan = false;
    }

    public void mulaiPermainan() {
        this.sedangBerjalan = true;
        this.pengelolaSkor.resetSkor();
        if (pembuatLevelAwal != null) {
            this.levelSaatIni = pembuatLevelAwal.get();
            this.levelSaatIni.mulaiLevel();
        }
    }

    public void akhiriPermainan() {
        this.sedangBerjalan = false;
    }

    public void ulangPermainan() {
        mulaiPermainan();
    }

    public Level getLevelSaatIni() {
        return levelSaatIni;
    }

    public PengelolaSkor getPengelolaSkor() {
        return pengelolaSkor;
    }

    public boolean isSedangBerjalan() {
        return sedangBerjalan;
    }
}