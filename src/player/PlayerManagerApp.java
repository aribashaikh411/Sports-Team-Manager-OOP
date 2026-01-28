
package player;

import javax.swing.*;
import java.awt.*;

public class PlayerManagerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Player Manager System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLocationRelativeTo(null);

            JPanel mainPanel = new JPanel(new CardLayout());
            LoginPanelGUI loginPanel = new LoginPanelGUI(mainPanel);
            mainPanel.add(loginPanel, "Login");

            frame.add(mainPanel);
            frame.setVisible(true);

            loginPanel.setName("Login");
        });
    }
}
