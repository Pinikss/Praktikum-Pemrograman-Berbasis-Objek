import game.PengelolaPermainan;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import ui.GamePanel;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            PengelolaPermainan game = new PengelolaPermainan();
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