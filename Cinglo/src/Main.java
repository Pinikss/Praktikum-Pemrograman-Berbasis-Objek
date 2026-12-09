import game.Level;
import game.PengelolaPermainan;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import model.BalokBatu;
import model.BalokKaca;
import model.KotakKayu;
import model.KucingBerat;
import model.KucingHitam;
import model.KucingOranye;
import model.KucingPutih;
import model.Tikus;
import ui.GamePanel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PengelolaPermainan game = new PengelolaPermainan(() -> {
                Level level = new Level();
                level.tambahKucing(new KucingOranye(150, 420));
                level.tambahKucing(new KucingHitam(110, 430));
                level.tambahKucing(new KucingPutih(75, 430));
                level.tambahKucing(new KucingBerat(40, 430));

                level.tambahObjek(new KotakKayu(560, 430));
                level.tambahObjek(new BalokKaca(620, 430));
                level.tambahObjek(new BalokBatu(680, 430));
                level.tambahObjek(new Tikus(620, 392));
                level.tambahObjek(new Tikus(680, 392));
                return level;
            });

            game.mulaiPermainan();

            JFrame frame = new JFrame("Game PBO - Kucing vs Tikus");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 540);
            frame.setLocationRelativeTo(null);
            frame.add(new GamePanel(game));
            frame.setVisible(true);
        });
    }
}