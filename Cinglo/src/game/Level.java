package game;

import java.util.ArrayList;
import java.util.List;
import model.Kucing;
import model.ObjekPenghancur;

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

    public boolean periksaPenyelesaian() {
        for (ObjekPenghancur obj : daftarObjek) {
            if (!obj.isHancur()) {
                return false;
            }
        }
        return true;
    }

    public List<Kucing> getDaftarKucing() {
        return daftarKucing;
    }

    public List<ObjekPenghancur> getDaftarObjek() {
        return daftarObjek;
    }
}