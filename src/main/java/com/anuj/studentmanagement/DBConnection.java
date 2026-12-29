package com.anuj.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates MySQL connections from environment variables:
 *
 * <ul>
 *   <li>{@code DB_URL} - JDBC URL
 *       (default {@code jdbc:mysql://localhost:3306/student_management})</li>
 *   <li>{@code DB_USER} - database username (default {@code root})</li>
 *   <li>{@code DB_PASSWORD} - database password (no default; required)</li>
 * </ul>
 *
 * Keeping these out of the source code means the same build works on
 * any machine and no credentials are committed to GitHub.
 */
public final class DBConnection {

    static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/student_management";
    static final String DEFAULT_USER = "root";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url(), user(), password());
    }

    private static String url() {
        return setting(System.getenv("DB_URL"), DEFAULT_URL);
    }

    private static String user() {
        return setting(System.getenv("DB_USER"), DEFAULT_USER);
    }

    private static String password() throws SQLException {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new SQLException(
                    "DB_PASSWORD environment variable is not set. "
                            + "Set it to your MySQL password before "
                            + "running the application.");
        }
        return password;
    }

    /** Returns the trimmed value, or the fallback when it is unset/blank. */
    static String setting(String value, String fallback) {
        return (value == null || value.isBlank()) ? fallback : value.trim();
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("MySQL Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " + e.getMessage());
        }
    }
}
