package com.stark.duck.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Logger;

public final class Database {
    private static final String URL = "jdbc:sqlite:products.db";
    private static final Logger logger = Logger.getLogger(Database.class.getName());

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL);
            try (Statement s = conn.createStatement()) {
                s.execute("PRAGMA foreign_keys=ON");
                s.execute("PRAGMA journal_mode=WAL");
            }
            logger.info("Database connection established.");
            return conn;
        } catch (SQLException e) {
            logger.severe("Failed to connect to database.");
            throw new RuntimeException("Database connection failed", e);
        }
    }

    public static void createTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS products (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                input INTEGER,
                category STRING,
                supplier STRING,
                description STRING,
                cost REAL,
                min_stock INTEGER,
                location STRING,
                entry_data STRING,
                bar_code STRING,
                output INTEGER,
                quantity INTEGER,
                price REAL
            );
        """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            logger.info("Table 'products' verified/created successfully.");
        } catch (SQLException e) {
            logger.severe("Failed to create table 'products'.");
            throw new RuntimeException("Create table failed", e);
        }
    }
}
