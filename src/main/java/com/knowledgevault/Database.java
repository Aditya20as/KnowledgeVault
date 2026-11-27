package com.knowledgevault;

import java.sql.*;

public class Database {

    private static final String URL =
            "jdbc:sqlite:knowledgevault.db";

    public static Connection connect() throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void initialize() {

        String sql = """
                CREATE TABLE IF NOT EXISTS notes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    content TEXT,
                    category TEXT,
                    favorite INTEGER DEFAULT 0
                )
                """;

        try (Connection con = connect();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);

            System.out.println("Database initialized successfully!");

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}