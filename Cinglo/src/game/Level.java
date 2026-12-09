package game;

import java.util.ArrayList;
import java.util.List;
import model.BalokBatu;
import model.BalokKaca;
import model.KotakKayu;
import model.Kucing;
import model.KucingBerat;
import model.KucingHitam;
import model.KucingOranye;
import model.KucingPutih;
import model.ObjekPenghancur;
import model.Tikus;

public class Level {
    private List<Kucing> daftarKucing;
    private List<ObjekPenghancur> daftarObjek;

    public Level() {
        this.daftarKucing = new ArrayList<>();
        this.daftarObjek = new ArrayList<>();
    }

    public void tambahKucing(Kucing kucing) {
        daftarKucing.add(kucing);
    }

    public void tambahObjek(ObjekPenghancur objek) {
        daftarObjek.add(objek);
    }

    public void mulaiLevel() {
        for (Kucing k : daftarKucing) {
            k.setPosisi(150, 420);
            k.setSedangTerbang(false);
        }
    }

    // Cek apakah semua musuh Tikus sudah dikalahkan
    public boolean periksaPenyelesaian() {
        for (ObjekPenghancur obj : daftarObjek) {
            if (obj instanceof Tikus && !obj.isHancur()) {
                return false;
            }
        }
        return true;
    }

    // Pembuatan konfigurasi objek tiap level menggunakan switch-case
    public static Level buatLevel(int nomorLevel) {
        Level level = new Level();

        switch (nomorLevel) {
            case 1:
                // Lineup Kucing Level 1
                level.tambahKucing(new KucingOranye(150, 420));
                level.tambahKucing(new KucingHitam(150, 420));
                level.tambahKucing(new KucingBerat(150, 420));

                // Rintangan & 1 Musuh Tikus
                level.tambahObjek(new KotakKayu(580, 420));
                level.tambahObjek(new BalokKaca(640, 420));
                level.tambahObjek(new Tikus(700, 420));
                level.tambahObjek(new KotakKayu(700, 360));
                break;

            case 2:
                // Lineup 4 Kucing Level 2
                level.tambahKucing(new KucingHitam(150, 420));
                level.tambahKucing(new KucingBerat(150, 420));
                level.tambahKucing(new KucingPutih(150, 420));
                level.tambahKucing(new KucingOranye(150, 420));

                // Benteng Depan (Batu & Kaca)
                level.tambahObjek(new BalokBatu(550, 420));
                level.tambahObjek(new BalokKaca(550, 360));

                // Area Tengah (Tikus 1 terlindung tumpukan)
                level.tambahObjek(new Tikus(620, 420));
                level.tambahObjek(new KotakKayu(620, 360));
                level.tambahObjek(new BalokKaca(620, 300));

                // Benteng Belakang (Tikus 2 di balik batu kedua)
                level.tambahObjek(new BalokBatu(690, 420));
                level.tambahObjek(new KotakKayu(690, 360));
                level.tambahObjek(new Tikus(750, 420));
                level.tambahObjek(new KotakKayu(750, 360));
                break;

            default:
                // Fallback jika nomor level di luar daftar
                return buatLevel(1);
        }

        return level;
    }

    public List<Kucing> getDaftarKucing() {
        return daftarKucing;
    }

    public List<ObjekPenghancur> getDaftarObjek() {
        return daftarObjek;
    }
}
