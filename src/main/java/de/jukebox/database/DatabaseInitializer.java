package de.jukebox.database;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    public static void initialize() throws SQLException, IOException {

        String sql = Files.readString(
                Path.of("database/schema.sql")
        );

        try (Connection connection = DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            for (String command : sql.split(";")) {

                if (!command.isBlank()) {
                    statement.execute(command.trim());
                }
            }

            System.out.println("Datenbank initialisiert!");
        }
    }
}