package com.anuj.studentmanagement;

import javax.swing.*;
import java.awt.*;

public class ForgotPassword extends JFrame {

    private JTextField emailField;
    private JTextField otpField;

    private JPasswordField newPasswordField;
    private JPasswordField confirmPasswordField;

    private JButton sendOTPButton;
    private JButton verifyOTPButton;
    private JButton resetButton;

    private boolean otpVerified = false;

    public ForgotPassword() {

        setTitle("Forgot Password");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(12, 1, 10, 10));
        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 40, 25, 40));

        JLabel heading = new JLabel(
                "Reset Your Password", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 22));

        emailField = new JTextField();
        otpField = new JTextField();

        newPasswordField = new JPasswordField();
        confirmPasswordField = new JPasswordField();

        sendOTPButton = new JButton("Send OTP");
        verifyOTPButton = new JButton("Verify OTP");
        resetButton = new JButton("Reset Password");

        otpField.setEnabled(false);
        verifyOTPButton.setEnabled(false);
        newPasswordField.setEnabled(false);
        confirmPasswordField.setEnabled(false);
        resetButton.setEnabled(false);

        panel.add(heading);
        panel.add(new JLabel("Registered Email:"));
        panel.add(emailField);
        panel.add(sendOTPButton);
        panel.add(new JLabel("Enter OTP:"));
        panel.add(otpField);
        panel.add(verifyOTPButton);
        panel.add(new JLabel("New Password:"));
        panel.add(newPasswordField);
        panel.add(new JLabel("Confirm Password:"));
        panel.add(confirmPasswordField);
        panel.add(resetButton);

        add(panel, BorderLayout.CENTER);

        sendOTPButton.addActionListener(e -> sendOTP());
        verifyOTPButton.addActionListener(e -> verifyOTP());
        resetButton.addActionListener(e -> resetPassword());

        setVisible(true);
    }

    
private void sendOTP() {

    String email;

    try {
        email = Validation.normalizeEmail(emailField.getText());
    } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
        return;
    }

    UserDAO dao = new UserDAO();

    if (!dao.emailExists(email)) {
        JOptionPane.showMessageDialog(this,
                "Email address not registered!");
        return;
    }

    String otp = OTPService.generateOTP(email);

    JOptionPane.showMessageDialog(this,
            "DEMO MODE\n\nYour OTP is: " + otp
            + "\n\nThis OTP expires in 5 minutes.",
            "Demo OTP",
            JOptionPane.INFORMATION_MESSAGE);

    otpField.setEnabled(true);
    verifyOTPButton.setEnabled(true);
    sendOTPButton.setEnabled(false);
}

    private void verifyOTP() {

        String email = emailField.getText().trim();
        String enteredOTP = otpField.getText().trim();

        if (OTPService.verifyOTP(email, enteredOTP)) {

            otpVerified = true;

            JOptionPane.showMessageDialog(this,
                    "OTP verified successfully!");

            emailField.setEnabled(false);
            otpField.setEnabled(false);
            verifyOTPButton.setEnabled(false);

            newPasswordField.setEnabled(true);
            confirmPasswordField.setEnabled(true);
            resetButton.setEnabled(true);

       } else {

    if (!OTPService.isOTPActive(email)) {

        JOptionPane.showMessageDialog(this,
                "OTP expired or maximum attempts reached. Request a new OTP.");

        otpField.setText("");
        otpField.setEnabled(false);
        verifyOTPButton.setEnabled(false);
        sendOTPButton.setEnabled(true);

    } else {

        JOptionPane.showMessageDialog(this,
                "Invalid OTP. Please try again.");
    }
}
    }

    private void resetPassword() {

        if (!otpVerified) {
            return;
        }

        String email = emailField.getText().trim();

        char[] passwordChars = newPasswordField.getPassword();
        char[] confirmChars = confirmPasswordField.getPassword();

        try {

            String password = new String(passwordChars);
            String confirmPassword = new String(confirmChars);

            try {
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

            if (dao.updatePassword(email, password)) {

                otpVerified = false;

                JOptionPane.showMessageDialog(this,
                        "Password changed successfully!");

                dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Password update failed.");
            }

        } finally {

            java.util.Arrays.fill(passwordChars, '\0');
            java.util.Arrays.fill(confirmChars, '\0');

            newPasswordField.setText("");
            confirmPasswordField.setText("");
        }
    }
}
