package com.anuj.studentmanagement;

import javax.swing.*;


import java.awt.*;

public class Register extends JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;

    public Register() {

        setTitle("Create Account");
        setSize(420, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(10, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel heading = new JLabel("Create New Account", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        usernameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back to Login");

        panel.add(heading);
        panel.add(new JLabel("Username:"));
panel.add(usernameField);

panel.add(new JLabel("Email Address:"));
panel.add(emailField);

panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Confirm Password:"));
        panel.add(confirmPasswordField);
        panel.add(registerButton);

        add(panel, BorderLayout.CENTER);
        add(backButton, BorderLayout.SOUTH);

        registerButton.addActionListener(e -> register());

        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    private void register() {

        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        char[] passwordChars = passwordField.getPassword();
        char[] confirmChars = confirmPasswordField.getPassword();

        try {
            String password = new String(passwordChars);
            String confirmPassword = new String(confirmChars);

            try {
                username = Validation.normalizeUsername(username);
                email = Validation.normalizeEmail(email);
                Validation.validatePassword(password);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this,
                        "Passwords do not match.");
                return;
            }

            UserDAO dao = new UserDAO();

if (dao.registerUser(username, email, password)) {
                JOptionPane.showMessageDialog(this,
                        "Registration successful! You can now log in.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Registration failed. Username may already exist.");
            }

        } finally {
            java.util.Arrays.fill(passwordChars, '\0');
            java.util.Arrays.fill(confirmChars, '\0');
            passwordField.setText("");
            confirmPasswordField.setText("");
        }
    }
}
