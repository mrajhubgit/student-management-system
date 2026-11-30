package com.anuj.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {

    // Register a new user
    public boolean registerUser(String username, String email, String password) {

        String sql = "INSERT INTO users (username, email, password_hash) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hashedPassword = BCrypt.hashpw(
                    password, BCrypt.gensalt(12));

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, hashedPassword);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    // Verify login credentials

// Check whether an email is registered
public boolean emailExists(String email) {

    String sql = "SELECT id FROM users WHERE email = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, email);

        try (ResultSet rs = ps.executeQuery()) {
            return rs.next();
        }

    } catch (Exception e) {
        System.out.println("Email check error: " + e.getMessage());
        return false;
    }
}

// Update password after OTP verification
public boolean updatePassword(String email, String newPassword) {

    String sql = "UPDATE users SET password_hash = ? WHERE email = ?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        String hashedPassword = BCrypt.hashpw(
                newPassword, BCrypt.gensalt(12));

        ps.setString(1, hashedPassword);
        ps.setString(2, email);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        System.out.println("Password update error: " + e.getMessage());
        return false;
    }
}

    public boolean loginUser(String username, String password) {

        String sql = "SELECT password_hash FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    return BCrypt.checkpw(password, storedHash);
                }
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return false;
    }
}
