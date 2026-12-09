package game;

public class PengelolaPermainan {
    private Level levelSaatIni;
    private PengelolaSkor pengelolaSkor;
    private int nomorLevelSaatIni;
    private static final int TOTAL_LEVEL = 2;

    public PengelolaPermainan() {
        this.pengelolaSkor = new PengelolaSkor();
        this.nomorLevelSaatIni = 1;
    }

    public void mulaiPermainan() {
        this.nomorLevelSaatIni = 1;
        this.levelSaatIni = Level.buatLevel(nomorLevelSaatIni);
        this.levelSaatIni.mulaiLevel();
    }

    // Dipanggil setiap kali giliran lontaran kucing selesai di panel Swing
    public void evaluasiStatusLevel(int indeksKucingAktif) {
        if (levelSaatIni == null) {
            return;
        }

        if (levelSaatIni.periksaPenyelesaian()) {
            // Semua Tikus di level ini kalah -> cek lanjut level atau tamat
            switch (nomorLevelSaatIni) {
                case 1:
                    nomorLevelSaatIni++;
                    levelSaatIni = Level.buatLevel(nomorLevelSaatIni);
                    levelSaatIni.mulaiLevel();
                    break;

                case 2:
                default:
                    akhiriPermainan();
                    break;
            }
        } else if (indeksKucingAktif >= levelSaatIni.getDaftarKucing().size()) {
            // Kucing sudah habis tapi masih ada Tikus bertahan -> ulang level saat ini
            ulangPermainan();
        }
    }

    public void ulangPermainan() {
        // Mengulang level yang sedang dimainkan tanpa reset ke level 1
        this.levelSaatIni = Level.buatLevel(nomorLevelSaatIni);
        this.levelSaatIni.mulaiLevel();
    }

    public void akhiriPermainan() {
        System.out.println("Permainan Selesai! Total Skor: " + pengelolaSkor.ambilSkor());
    }

    public Level getLevelSaatIni() {
        return levelSaatIni;
    }

    public PengelolaSkor getPengelolaSkor() {
        return pengelolaSkor;
    }

    public int getNomorLevelSaatIni() {
        return nomorLevelSaatIni;
    }
}
