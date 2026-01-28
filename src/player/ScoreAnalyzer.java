package player;

import javax.swing.table.DefaultTableModel;
import oopsp.Player;

public class ScoreAnalyzer {

    public static int getTotalScore(DefaultTableModel model, int scoreColumnIndex) {
        int total = 0;

        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                String value = model.getValueAt(i, scoreColumnIndex).toString();
                total += Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.err.println("Invalid score format at row " + i + ": " + e.getMessage());
            }
        }
        return total;
    }

    public static int getTotalScoreFromPlayers(java.util.List<Player> players, String teamFilter) {
        int total = 0;
        for (Player player : players) {
            if (player.getTeam().equalsIgnoreCase(teamFilter)) {
                total += player.getScore();
            }
        }
        return total;
    }
}