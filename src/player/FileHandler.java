/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package player;

import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_NAME = "players.txt";

    public static void savePlayer(String category, String[] playerData) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            writer.println(category + "," + String.join(",", playerData));
        } catch (IOException e) {
            System.err.println("Error saving player to file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void loadPlayers(String category, DefaultTableModel teamAModel, DefaultTableModel teamBModel) {
        teamAModel.setRowCount(0);
        teamBModel.setRowCount(0);

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equalsIgnoreCase(category)) {
                    String name = parts[1];
                    String id = parts[2];
                    String score = parts[3];
                    String team = parts[4];
                    String position = parts[5];

                    String[] row = {name, id, score, position};

                    if (team.equalsIgnoreCase("A")) {
                        teamAModel.addRow(row);
                    } else if (team.equalsIgnoreCase("B")) {
                        teamBModel.addRow(row);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading players from file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void deletePlayer(String playerId, String category) {
        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp_players.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            boolean playerFound = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equalsIgnoreCase(category) && parts[2].equals(playerId)) {
                    playerFound = true;
                } else {
                    writer.println(line);
                }
            }
            if (!playerFound) {
                System.out.println("Player with ID " + playerId + " not found for deletion in category " + category);
            }

        } catch (IOException e) {
            System.err.println("Error deleting player from file: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        if (!inputFile.delete()) {
            System.err.println("Could not delete original file.");
            return;
        }
        if (!tempFile.renameTo(inputFile)) {
            System.err.println("Could not rename temporary file.");
        }
    }

    public static void updatePlayer(String playerId, String category, String newName, int newScore, String newTeam, String newPosition) {
        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp_players.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            boolean playerUpdated = false;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6 && parts[0].equalsIgnoreCase(category) && parts[2].equals(playerId)) {
                    writer.println(category + "," + newName + "," + playerId + "," + newScore + "," + newTeam + "," + newPosition);
                    playerUpdated = true;
                } else {
                    writer.println(line);
                }
            }
            if (!playerUpdated) {
                System.out.println("Player with ID " + playerId + " not found for update in category " + category);
            }

        } catch (IOException e) {
            System.err.println("Error updating player in file: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        if (!inputFile.delete()) {
            System.err.println("Could not delete original file for update.");
            return;
        }
        if (!tempFile.renameTo(inputFile)) {
            System.err.println("Could not rename temporary file for update.");
        }
    }
}
