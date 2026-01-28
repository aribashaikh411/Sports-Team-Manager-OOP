
package player;
import oopsp.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginPanelGUI extends JPanel {
    public LoginPanelGUI(JPanel mainPanel) {
        setLayout(new GridLayout(6, 2, 10, 10));
        JTextField nameField = new JTextField();
        JTextField idField = new JTextField();

        String[] categories = {"Cricket", "Football"};
        JComboBox<String> categoryBox = new JComboBox<>(categories);
        JButton enterButton = new JButton("Enter");

        add(new JLabel("Name:"));
        add(nameField);

        add(new JLabel("ID:"));
        add(idField);

        add(new JLabel("Category:"));
        add(categoryBox);

        add(new JLabel("Press to Continue:"));
        add(enterButton);

        enterButton.addActionListener(e -> {
            String category = (String) categoryBox.getSelectedItem();
            CardLayout cl = (CardLayout) mainPanel.getLayout();

            if (category.equals("Cricket")) {
                if (!isPanelAdded(mainPanel, "Cricket")) {
                    CricketTeamPanel cricketPanel = new CricketTeamPanel();
                    mainPanel.add(cricketPanel, "Cricket");
                    cricketPanel.setName("Cricket");
                }
                cl.show(mainPanel, "Cricket");
                for (Component comp : mainPanel.getComponents()) {
                    if (comp instanceof CricketTeamPanel) {
                        ((CricketTeamPanel) comp).loadAndDisplayPlayers();
                        break;
                    }
                }
            } else if (category.equals("Football")) {
                if (!isPanelAdded(mainPanel, "Football")) {
                    FootballTeamPanel footballPanel = new FootballTeamPanel();
                    mainPanel.add(footballPanel, "Football");
                    footballPanel.setName("Football");
                }
                cl.show(mainPanel, "Football");
                for (Component comp : mainPanel.getComponents()) {
                    if (comp instanceof FootballTeamPanel) {
                        ((FootballTeamPanel) comp).loadAndDisplayPlayers();
                        break;
                    }
                }
            }
        });
    }

    private boolean isPanelAdded(JPanel mainPanel, String panelName) {
        for (Component comp : mainPanel.getComponents()) {
            if (comp.getName() != null && comp.getName().equals(panelName)) {
                return true;
            }
        }
        return false;
    }
}
