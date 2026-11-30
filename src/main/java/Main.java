import java.math.BigInteger;

import javax.swing.SwingUtilities;
import com.formdev.flatlaf.FlatLightLaf;
import gui.MainWindow;
import gui.NewMainWindow;
import logic.Encryption;
public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> {
            NewMainWindow window = new NewMainWindow();
            window.setVisible(true);
        });
    }
}
