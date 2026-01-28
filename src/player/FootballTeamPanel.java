package player;

import oopsp.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Vector;

public class FootballTeamPanel extends JPanel {

    private DefaultTableModel teamAModel;
    private DefaultTableModel teamBModel;

    private JTextField nameField, idField, scoreField, teamField, positionField;
    private JLabel scoreALabel, scoreBLabel;

    public FootballTeamPanel() {
        setLayout(new BorderLayout());

        teamAModel = new DefaultTableModel(new String[]{"Name", "ID", "Score", "Position"}, 0);
        teamBModel = new DefaultTableModel(new String[]{"Name", "ID", "Score", "Position"}, 0);

        JTable teamATable = new JTable(teamAModel);
        JTable teamBTable = new JTable(teamBModel);

        nameField = new JTextField();
        idField = new JTextField();
        scoreField = new JTextField();
        teamField = new JTextField();
        positionField = new JTextField();

        JPanel inputPanel = new JPanel(new GridLayout(5, 2));
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);
        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Score:")); inputPanel.add(scoreField);
        inputPanel.add(new JLabel("Team (A/B):")); inputPanel.add(teamField);
        inputPanel.add(new JLabel("Position:")); inputPanel.add(positionField);

        JButton insertBtn = new JButton("INSERT");
        JButton deleteBtn = new JButton("DELETE");
        JButton showBtn = new JButton("SHOW");
        JButton clearBtn = new JButton("CLEAR");
        JButton updateBtn = new JButton("UPDATE");

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(insertBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(showBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(updateBtn);

        scoreALabel = new JLabel("Team A Score: 0");
        scoreBLabel = new JLabel("Team B Score: 0");
        JPanel scorePanel = new JPanel(new GridLayout(2, 1));
        scorePanel.add(scoreALabel);
        scorePanel.add(scoreBLabel);

        insertBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String scoreStr = scoreField.getText().trim();
            String team = teamField.getText().trim();
            String position = positionField.getText().trim();

            if (name.isEmpty() || id.isEmpty() || scoreStr.isEmpty() || team.isEmpty() || position.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int score;
            try {
                score = Integer.parseInt(scoreStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Score must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!team.equalsIgnoreCase("A") && !team.equalsIgnoreCase("B")) {
                JOptionPane.showMessageDialog(this, "Team must be 'A' or 'B'.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (isPlayerIdTaken(id, teamAModel) || isPlayerIdTaken(id, teamBModel)) {
                JOptionPane.showMessageDialog(this, "Player with ID " + id + " already exists. Please use a unique ID.", "Duplicate ID Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                String[] playerData = {name, id, scoreStr, team, position};
                FileHandler.savePlayer("Football", playerData);

                loadAndDisplayPlayers();
                JOptionPane.showMessageDialog(this, "Player inserted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error inserting player: " + ex.getMessage(), "File Handling Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteBtn.addActionListener(e -> {
            int selectedRowA = teamATable.getSelectedRow();
            int selectedRowB = teamBTable.getSelectedRow();

            String playerIdToDelete = null;
            if (selectedRowA != -1) {
                playerIdToDelete = (String) teamAModel.getValueAt(selectedRowA, 1);
            } else if (selectedRowB != -1) {
                playerIdToDelete = (String) teamBModel.getValueAt(selectedRowB, 1);
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row to delete.", "No Row Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete player with ID: " + playerIdToDelete + "?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    FileHandler.deletePlayer(playerIdToDelete, "Football");
                    loadAndDisplayPlayers();
                    JOptionPane.showMessageDialog(this, "Player deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error deleting player: " + ex.getMessage(), "File Handling Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        showBtn.addActionListener(e -> {
            loadAndDisplayPlayers();
            JOptionPane.showMessageDialog(this, "Players loaded from file.", "Info", JOptionPane.INFORMATION_MESSAGE);
        });

        clearBtn.addActionListener(e -> {
            clearFields();
        });

        updateBtn.addActionListener(e -> {
            String idToUpdate = idField.getText().trim();
            if (idToUpdate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the ID of the player to update.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String name = nameField.getText().trim();
            String scoreStr = scoreField.getText().trim();
            String team = teamField.getText().trim();
            String position = positionField.getText().trim();

            if (name.isEmpty() || scoreStr.isEmpty() || team.isEmpty() || position.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Name, Score, Team, and Position fields must be filled for update.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int score;
            try {
                score = Integer.parseInt(scoreStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Score must be a valid number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!team.equalsIgnoreCase("A") && !team.equalsIgnoreCase("B")) {
                JOptionPane.showMessageDialog(this, "Team must be 'A' or 'B'.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                FileHandler.updatePlayer(idToUpdate, "Football", name, score, team, position);

                loadAndDisplayPlayers();
                JOptionPane.showMessageDialog(this, "Player updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating player: " + ex.getMessage(), "File Handling Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        teamATable.getModel().addTableModelListener(e -> updateScores());
        teamBTable.getModel().addTableModelListener(e -> updateScores());

        JPanel tablePanel = new JPanel(new GridLayout(2, 1));
        tablePanel.add(new JScrollPane(teamATable));
        tablePanel.add(new JScrollPane(teamBTable));

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
        add(tablePanel, BorderLayout.CENTER);
        add(scorePanel, BorderLayout.EAST);

        loadAndDisplayPlayers();
    }

    private void clearFields() {
        nameField.setText("");
        idField.setText("");
        scoreField.setText("");
        teamField.setText("");
        positionField.setText("");
    }

    public void loadAndDisplayPlayers() {
        FileHandler.loadPlayers("Football", teamAModel, teamBModel);
        updateScores();
    }

    private void updateScores() {
        int totalA = ScoreAnalyzer.getTotalScore(teamAModel, 2);
        int totalB = ScoreAnalyzer.getTotalScore(teamBModel, 2);

        scoreALabel.setText("Team A Score: " + totalA);
        scoreBLabel.setText("Team B Score: " + totalB);

        if (totalA > totalB) {
            scoreALabel.setForeground(Color.BLUE);
            scoreBLabel.setForeground(Color.RED);
        } else if (totalB > totalA) {
            scoreALabel.setForeground(Color.RED);
            scoreBLabel.setForeground(Color.BLUE);
        } else {
            scoreALabel.setForeground(Color.BLACK);
            scoreBLabel.setForeground(Color.BLACK);
        }
    }

    private boolean isPlayerIdTaken(String id, DefaultTableModel model) {
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 1).equals(id)) {
                return true;
            }
        }
        return false;
    }
}