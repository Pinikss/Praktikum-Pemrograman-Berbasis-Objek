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
                level.tambahKucing(new KucingBerat(40, 400));
                level.tambahKucing(new KucingOranye(5, 430));

                level.tambahObjek(new KotakKayu(950, 430));
                level.tambahObjek(new BalokKaca(1000, 430));
                level.tambahObjek(new BalokBatu(1050, 430));
                level.tambahObjek(new Tikus(1000, 392));
                level.tambahObjek(new Tikus(1050, 392));
                return level;
            });

            game.mulaiPermainan();

            JFrame frame = new JFrame("CingLo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1200, 720);
            frame.setLocationRelativeTo(null);
            frame.add(new GamePanel(game));
            frame.setVisible(true);
        });
    }
}