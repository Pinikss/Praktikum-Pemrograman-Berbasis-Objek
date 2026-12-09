package ui;

import game.Level;
import game.PapanPegas;
import game.PengelolaPermainan;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Timer;
import model.Kucing;
import model.ObjekPenghancur;

public class GamePanel extends JPanel {
    private PengelolaPermainan pengelolaPermainan;
    private PapanPegas papanPegas;
    private int indeksKucingAktif = 0;
    private int levelTerakhir = -1;
    private Image backgroundImg;
    private String statusPesan = "Arahkan sudut & kekuatan, lalu tekan SPASI / Klik Lontar! (F = Skill Kucing)";
    private JButton tombolLontar;
    private JButton tombolUlang;

    public GamePanel(PengelolaPermainan pengelolaPermainan) {
        this.pengelolaPermainan = pengelolaPermainan;
        this.papanPegas = new PapanPegas();
        setLayout(null);
        setFocusable(true);

        URL bgUrl = getClass().getResource("/images/background.png");
        if (bgUrl != null) {
            backgroundImg = new ImageIcon(bgUrl).getImage();
        }

        setupKontrolTombol();
        setupInputKeyboard();
        setupInputMouse();
        sinkronkanLevelDanGiliran();

        Timer timer = new Timer(16, e -> updateGame());
        timer.start();
    }

    private void setupKontrolTombol() {
        tombolLontar = new JButton("Lontarkan");
        tombolLontar.setBounds(20, 20, 110, 32);
        tombolLontar.addActionListener(e -> {
            lontarkanKucingSaatIni();
            requestFocusInWindow();
        });
        add(tombolLontar);

        tombolUlang = new JButton("Ulangi");
        tombolUlang.setBounds(140, 20, 90, 32);
        tombolUlang.addActionListener(e -> {
            pengelolaPermainan.ulangPermainan();
            indeksKucingAktif = 0;
            levelTerakhir = pengelolaPermainan.getNomorLevelSaatIni();
            resetGiliran();
            statusPesan = "Level " + pengelolaPermainan.getNomorLevelSaatIni() + " diulang! Hancurkan semua tikus.";
            requestFocusInWindow();
        });
        add(tombolUlang);
    }

    private void setupInputKeyboard() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> papanPegas.aturSudut(papanPegas.getSudut() + 3);
                    case KeyEvent.VK_DOWN -> papanPegas.aturSudut(papanPegas.getSudut() - 3);
                    case KeyEvent.VK_RIGHT -> papanPegas.aturKekuatan(papanPegas.getKekuatan() + 1);
                    case KeyEvent.VK_LEFT -> papanPegas.aturKekuatan(papanPegas.getKekuatan() - 1);
                    case KeyEvent.VK_SPACE -> lontarkanKucingSaatIni();
                    case KeyEvent.VK_F -> {
                        Kucing aktif = getKucingAktif();
                        if (aktif != null && aktif.isSedangTerbang()) {
                            aktif.gunakanKemampuan();
                            statusPesan = aktif.getNama() + " menggunakan kemampuan khusus!";
                        }
                    }
                }
            }
        });
    }

    private void setupInputMouse() {
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
                Kucing aktif = getKucingAktif();
                if (aktif != null && aktif.isSedangTerbang()) {
                    aktif.gunakanKemampuan();
                    statusPesan = aktif.getNama() + " mengaktifkan skill!";
                } else {
                    double dx = e.getX() - 150.0;
                    double dy = 420.0 - e.getY();
                    double sudutBaru = Math.toDegrees(Math.atan2(Math.max(5, dy), Math.max(10, dx)));
                    double jarak = Math.hypot(dx, dy) / 14.0;
                    papanPegas.aturSudut(sudutBaru);
                    papanPegas.aturKekuatan(jarak);
                    statusPesan = String.format("Sudut: %.0f° | Kekuatan: %.1f (Tekan SPASI untuk melontar)",
                            papanPegas.getSudut(), papanPegas.getKekuatan());
                }
            }
        });
    }

    private Kucing getKucingAktif() {
        Level level = pengelolaPermainan.getLevelSaatIni();
        if (level == null || indeksKucingAktif >= level.getDaftarKucing().size()) {
            return null;
        }
        return level.getDaftarKucing().get(indeksKucingAktif);
    }

    private void sinkronkanLevelDanGiliran() {
        int levelSekarang = pengelolaPermainan.getNomorLevelSaatIni();
        if (levelSekarang != levelTerakhir) {
            levelTerakhir = levelSekarang;
            indeksKucingAktif = 0;
        }
        resetGiliran();
    }

    private void resetGiliran() {
        Level level = pengelolaPermainan.getLevelSaatIni();
        if (level == null) {
            return;
        }

        List<Kucing> daftarKucing = level.getDaftarKucing();
        int posisiAntreanX = 110;
        int jarakAntarKucing = 40;
        int yTanah = 430;

        for (int i = indeksKucingAktif; i < daftarKucing.size(); i++) {
            Kucing kucing = daftarKucing.get(i);
            kucing.setSedangTerbang(false);

            if (i == indeksKucingAktif) {
                kucing.setPosisi(150, 420);
            } else {
                kucing.setPosisi(posisiAntreanX, yTanah);
                posisiAntreanX -= jarakAntarKucing;
            }
        }
    }

    private void lontarkanKucingSaatIni() {
        Kucing aktif = getKucingAktif();
        if (aktif != null && !aktif.isSedangTerbang()) {
            papanPegas.lontarkan(aktif);
            statusPesan = aktif.getNama() + " meluncur! Tekan F atau klik layar untuk skill.";
        }
    }

    private void updateGame() {
        Level level = pengelolaPermainan.getLevelSaatIni();
        if (level == null) {
            repaint();
            return;
        }

        Kucing aktif = getKucingAktif();
        if (aktif != null && aktif.isSedangTerbang()) {
            aktif.bergerak();

            for (ObjekPenghancur obj : level.getDaftarObjek()) {
                if (!obj.isHancur()) {
                    double jarak = Math.hypot(aktif.getPosisiX() - obj.getPosisiX(), aktif.getPosisiY() - obj.getPosisiY());
                    if (jarak <= 38.0) {
                        obj.terimaKerusakan(aktif.getKekuatanBenturan());
                        if (obj.isHancur() && !obj.isPoinSudahDihitung()) {
                            obj.setPoinSudahDihitung(true);
                            pengelolaPermainan.getPengelolaSkor().tambahSkor(obj.getNilaiPoin());
                        }
                        aktif.setSedangTerbang(false);
                        break;
                    }
                }
            }

            if (aktif.getPosisiY() >= 450 || aktif.getPosisiX() > getWidth() + 40) {
                aktif.setSedangTerbang(false);
            }

            if (!aktif.isSedangTerbang()) {
                int levelSebelum = pengelolaPermainan.getNomorLevelSaatIni();
                boolean selesaiSebelum = level.periksaPenyelesaian();

                indeksKucingAktif++;
                pengelolaPermainan.evaluasiStatusLevel(indeksKucingAktif);

                int levelSesudah = pengelolaPermainan.getNomorLevelSaatIni();
                if (levelSesudah != levelSebelum) {
                    indeksKucingAktif = 0;
                    levelTerakhir = levelSesudah;
                    resetGiliran();
                    statusPesan = "Level " + levelSebelum + " selesai! Lanjut ke Level " + levelSesudah + ".";
                } else if (selesaiSebelum) {
                    statusPesan = "Selamat! Semua level selesai. Skor akhir: " + pengelolaPermainan.getPengelolaSkor().ambilSkor();
                } else if (indeksKucingAktif >= pengelolaPermainan.getLevelSaatIni().getDaftarKucing().size()) {
                    indeksKucingAktif = 0;
                    resetGiliran();
                    statusPesan = "Kucing habis! Level " + levelSesudah + " diulang otomatis.";
                } else {
                    resetGiliran();
                }
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImg != null) {
            g.drawImage(backgroundImg, 0, -25, getWidth(), getHeight(), null);
        } else {
            g.setColor(new Color(185, 225, 250));
            g.fillRect(0, 0, getWidth(), getHeight());
        }

        // Gambar tanah
        g.setColor(new Color(57, 57, 57));
        g.fillRect(0, 650, getWidth(), getHeight() - 450);

        // Gambar papan pegas
        g.setColor(new Color(120, 70, 30));
        g.fillRect(142, 420, 16, 30);

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        gambarPreviewLintasan(g2);

        Level level = pengelolaPermainan.getLevelSaatIni();
        if (level != null) {
            for (ObjekPenghancur obj : level.getDaftarObjek()) {
                obj.gambar(g);
            }
            for (int i = indeksKucingAktif; i < level.getDaftarKucing().size(); i++) {
                level.getDaftarKucing().get(i).gambar(g);
            }
        }

        // HUD Skor, Level & Informasi
        g.setColor(Color.BLACK);
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.drawString("Level: " + pengelolaPermainan.getNomorLevelSaatIni(), 640, 38);
        g.drawString("Skor: " + pengelolaPermainan.getPengelolaSkor().ambilSkor(), 750, 38);
        g.drawString(String.format("Sudut: %.0f° | Kekuatan: %.1f", papanPegas.getSudut(), papanPegas.getKekuatan()), 250, 38);

        g.setFont(new Font("SansSerif", Font.PLAIN, 13));
        g.drawString(statusPesan, 20, 480);
    }

    private void gambarPreviewLintasan(Graphics2D g2) {
        Kucing aktif = getKucingAktif();
        if (aktif == null || aktif.isSedangTerbang()) {
            return;
        }

        double radian = Math.toRadians(papanPegas.getSudut());
        double laju = papanPegas.getKekuatan() * aktif.getKecepatan();
        double vxSim = laju * Math.cos(radian);
        double vySim = -laju * Math.sin(radian);
        double xSim = aktif.getPosisiX();
        double ySim = aktif.getPosisiY();
        double gravitasi = 0.35;

        g2.setColor(new Color(255, 255, 255, 255));
        int jumlahTitik = 28;
        int langkahPerTitik = 3;

        for (int i = 1; i <= jumlahTitik; i++) {
            for (int s = 0; s < langkahPerTitik; s++) {
                xSim += vxSim;
                ySim += vySim;
                vySim += gravitasi;
            }

            if (ySim >= 450 || xSim > getWidth()) {
                break;
            }

            int diameter = Math.max(4, 10 - (i / 5));
            g2.fillOval((int) xSim - diameter / 2, (int) ySim - diameter / 2, diameter, diameter);
        }
    }
}