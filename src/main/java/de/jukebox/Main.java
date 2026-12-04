package de.jukebox;

import de.jukebox.database.DatabaseConnection;
import de.jukebox.database.DatabaseInitializer;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class Main {

    public static void main(String[] args) {

        System.out.println("Jukebox wird gestartet ...");

        try {

            DatabaseInitializer.initialize();

            try (Connection connection = DatabaseConnection.getConnection();
                 Statement statement = connection.createStatement();
                 ResultSet result = statement.executeQuery(
                         "SELECT name FROM sqlite_master WHERE type='table'")) {

                System.out.println("Datenbankverbindung erfolgreich!");
                System.out.println("\nVorhandene Tabellen:");

                while (result.next()) {
                    System.out.println("- " + result.getString("name"));
                }
            }

        } catch (SQLException | IOException e) {
            System.err.println("Fehler:");
            System.err.println(e.getMessage());
        }
    }
}