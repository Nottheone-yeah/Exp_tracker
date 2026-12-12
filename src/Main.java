import com.formdev.flatlaf.FlatLightLaf;
import gui.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import java.awt.Font;

public class Main {
    public static void main(String[] args) {
        // 1. Set the modern FlatLaf Look and Feel
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());

            // 2. Set a modern default font for the whole app
            // "Segoe UI" is the standard modern Windows font, 14pt is easier to read
            UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 14));

        } catch (Exception ex) {
            System.err.println("Failed to initialize FlatLaf");
        }

        // 3. Launch the app safely on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}