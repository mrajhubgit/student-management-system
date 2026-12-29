package com.anuj.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

/**
 * Database access for user accounts. Passwords are only ever stored
 * as BCrypt hashes.
 */
public class UserDAO {

    private final StudentDAO.ConnectionProvider connectionProvider;

    public UserDAO() {
        this(DBConnection::getConnection);
    }

    public UserDAO(StudentDAO.ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    // Register a new user
    public boolean registerUser(String username, String email, String password) {
        final String normalizedUsername;
        final String normalizedEmail;
        try {
            normalizedUsername = Validation.normalizeUsername(username);
            normalizedEmail = Validation.normalizeEmail(email);
            Validation.validatePassword(password);
        } catch (IllegalArgumentException e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }

        String sql = "INSERT INTO users (username, email, password_hash) "
                + "VALUES (?, ?, ?)";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, normalizedUsername);
            ps.setString(2, normalizedEmail);
            ps.setString(3, BCrypt.hashpw(password, BCrypt.gensalt(12)));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    // Verify login credentials
    public boolean loginUser(String username, String password) {
        if (username == null || username.isBlank() || password == null) {
            return false;
        }

        String sql = "SELECT password_hash FROM users WHERE username = ?";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username.trim());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    return storedHash != null
                            && BCrypt.checkpw(password, storedHash);
                }
            }

        } catch (Exception e) {
            // Also covers a malformed stored hash, which BCrypt rejects.
            System.out.println("Login error: " + e.getMessage());
        }

        return false;
    }

    // Check whether an email is registered
    public boolean emailExists(String email) {
        final String normalizedEmail;
        try {
            normalizedEmail = Validation.normalizeEmail(email);
        } catch (IllegalArgumentException e) {
            return false;
        }

        String sql = "SELECT id FROM users WHERE email = ?";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, normalizedEmail);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Email check error: " + e.getMessage());
            return false;
        }
    }

    // Update password after OTP verification
    public boolean updatePassword(String email, String newPassword) {
        final String normalizedEmail;
        try {
            normalizedEmail = Validation.normalizeEmail(email);
            Validation.validatePassword(newPassword);
        } catch (IllegalArgumentException e) {
            System.out.println("Password update error: " + e.getMessage());
            return false;
        }

        String sql = "UPDATE users SET password_hash = ? WHERE email = ?";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, BCrypt.hashpw(newPassword, BCrypt.gensalt(12)));
            ps.setString(2, normalizedEmail);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Password update error: " + e.getMessage());
            return false;
        }
    }
}
