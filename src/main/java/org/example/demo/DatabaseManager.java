package org.example.demo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:C:\\Users\\redmi\\IdeaProjects\\demo\\all_instruction.db";
    private static final String TABLE_NAME = "instructions";

    public DatabaseManager() {
        createTable();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS " + TABLE_NAME + " (\"id\" INTEGER PRIMARY KEY AUTOINCREMENT, \"name\" TEXT NOT NULL, \"args\" TEXT)";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            // Error creating table
        }
    }

    public void insertCommand(Command command) {
        String sql = "INSERT INTO " + TABLE_NAME + "(name, args) VALUES(?,?)";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, command.get_name());
            pstmt.setString(2, command.getJoinedArgs());
            pstmt.executeUpdate();

            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    // Update the command object with the actual ID from the database
                    // This will be handled by setting the id in MainFrameController's add instruction method
                    // For now, we just ensure the ID is generated, the Command object itself will handle its own ID management.
                }
            }
        } catch (SQLException e) {
            // Error inserting command
        }
    }

    public List<Command> getAllCommands() {
        List<Command> commands = new ArrayList<>();
        String sql = "SELECT id, name, args FROM " + TABLE_NAME;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String argsString = rs.getString("args");

                String[] args;
                if (argsString != null && !argsString.isEmpty()) {
                    if (argsString.contains(",")) {
                        args = argsString.split(",");
                    } else {
                        // Handle cases where there might be only one argument or no comma
                        args = new String[]{argsString};
                    }
                } else {
                    args = new String[]{};
                }
                commands.add(new Command(id, name, args));
            }
        } catch (SQLException e) {
            // Error retrieving commands
        }
        return commands;
    }

    public void updateCommand(Command command) {
        String sql = "UPDATE " + TABLE_NAME + " SET name = ?, args = ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, command.get_name());
            pstmt.setString(2, command.getJoinedArgs());
            pstmt.setInt(3, command.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            // Error updating command
        }
    }

    public void deleteCommand(int id) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            // Error deleting command
        }
    }

    public void clearAllCommands() {
        String sql = "DELETE FROM " + TABLE_NAME;
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            // Error clearing commands
        }
    }
}
