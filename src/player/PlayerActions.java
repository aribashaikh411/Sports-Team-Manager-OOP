package player;

import java.util.List;

public interface PlayerActions {
    void insertPlayer(String category, String[] playerData);
    void deletePlayer(String playerId, String category);
    List<Player> getAllPlayers(String category);
    void updatePlayer(String playerId, String category, String newName, int newScore, String newTeam, String newPosition);
}
