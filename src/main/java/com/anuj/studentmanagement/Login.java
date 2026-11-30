package com.anuj.studentmanagement;

import javax.swing.*;

import com.anuj.studentmanagement.StudentManagementGUI;

import java.awt.*;

public class Login extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color NAVY = new Color(19, 32, 57);
    private final Color BLUE = new Color(55, 110, 235);
    private final Color LIGHT = new Color(245, 247, 252);

    public Login() {

        setTitle("SMS | Admin Portal");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new GridLayout(1, 2));
        main.setBackground(Color.WHITE);

        // LEFT PANEL
        JPanel left = new JPanel();
        left.setBackground(NAVY);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBorder(BorderFactory.createEmptyBorder(
                75, 55, 60, 40));

        JLabel logo = new JLabel("SMS.");
        logo.setFont(new Font("Arial", Font.BOLD, 38));
        logo.setForeground(Color.WHITE);

        JLabel welcome = new JLabel(
                "<html>Manage your<br>students smarter.</html>");
        welcome.setFont(new Font("Arial", Font.BOLD, 34));
        welcome.setForeground(Color.WHITE);

        JLabel description = new JLabel(
                "<html>Welcome to your Student Management Portal.<br>" +
                "Manage student records with ease and efficiency.</html>");
        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(190, 204, 226));

        JLabel icon = new JLabel("✦");
        icon.setFont(new Font("Arial", Font.BOLD, 100));
        icon.setForeground(new Color(95, 145, 255));

        left.add(logo);
        left.add(Box.createVerticalStrut(100));
        left.add(welcome);
        left.add(Box.createVerticalStrut(22));
        left.add(description);
        left.add(Box.createVerticalStrut(55));
        left.add(icon);

        // RIGHT PANEL
        JPanel right = new JPanel();
        right.setBackground(LIGHT);
        right.setLayout(new GridBagLayout());

        JPanel form = new JPanel();
        form.setBackground(Color.WHITE);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 240)),
                BorderFactory.createEmptyBorder(
                        40, 40, 40, 40)));

        form.setPreferredSize(new Dimension(370, 390));

        JLabel heading = new JLabel("Admin Login");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(NAVY);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Enter your details to continue");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel userLabel = new JLabel("USERNAME");
        styleLabel(userLabel);

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passLabel = new JLabel("PASSWORD");
        styleLabel(passLabel);

        passwordField = new JPasswordField();
        styleField(passwordField);

        // SHOW / HIDE PASSWORD
char defaultEchoChar = passwordField.getEchoChar();

JCheckBox showPassword = new JCheckBox("Show password");
showPassword.setFont(new Font("Arial", Font.PLAIN, 12));
showPassword.setBackground(Color.WHITE);
showPassword.setFocusPainted(false);
showPassword.setAlignmentX(Component.LEFT_ALIGNMENT);

showPassword.addActionListener(e -> {
    if (showPassword.isSelected()) {
        passwordField.setEchoChar((char) 0);
    } else {
        passwordField.setEchoChar(defaultEchoChar);
    }
});

        JButton loginButton = new JButton("Sign In");
        JButton forgotPasswordButton = new JButton("Forgot Password?");

forgotPasswordButton.setFont(new Font("Arial", Font.PLAIN, 13));
forgotPasswordButton.setForeground(BLUE);
forgotPasswordButton.setBackground(Color.WHITE);
forgotPasswordButton.setBorderPainted(false);
forgotPasswordButton.setFocusPainted(false);
forgotPasswordButton.setCursor(
        Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

forgotPasswordButton.addActionListener(
        e -> new ForgotPassword());
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setBackground(BLUE);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 45));
        loginButton.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

                JButton registerButton = new JButton("Create New Account");

registerButton.setFont(new Font("Arial", Font.BOLD, 14));
registerButton.setBackground(Color.WHITE);
registerButton.setForeground(BLUE);
registerButton.setFocusPainted(false);
registerButton.setBorder(BorderFactory.createLineBorder(BLUE));
registerButton.setAlignmentX(Component.LEFT_ALIGNMENT);
registerButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

registerButton.addActionListener(e -> new Register());

        loginButton.addActionListener(e -> login());

        JLabel footer = new JLabel(
                "Student Management System");
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(Color.GRAY);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        form.add(heading);
        form.add(Box.createVerticalStrut(10));
        form.add(subtitle);
        form.add(Box.createVerticalStrut(35));

        form.add(userLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(usernameField);
        form.add(Box.createVerticalStrut(22));

        form.add(passLabel);
        form.add(Box.createVerticalStrut(8));
        form.add(passwordField);
        form.add(Box.createVerticalStrut(5));
        form.add(showPassword);
        form.add(Box.createVerticalStrut(30));

       form.add(loginButton);
form.add(Box.createVerticalStrut(8));

form.add(forgotPasswordButton);
form.add(Box.createVerticalStrut(8));

form.add(registerButton);
form.add(Box.createVerticalStrut(25));
form.add(footer);

        right.add(form);

        main.add(left);
        main.add(right);

        add(main);

        getRootPane().setDefaultButton(loginButton);

        setVisible(true);
    }

    private void styleLabel(JLabel label) {
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(NAVY);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setPreferredSize(new Dimension(280, 43));
        field.setMaximumSize(new Dimension(
                Integer.MAX_VALUE, 43));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

   
private void login() {

    String username = usernameField.getText().trim();
    char[] passwordChars = passwordField.getPassword();

    try {
        String password = new String(passwordChars);

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter username and password.");
            return;
        }

        UserDAO dao = new UserDAO();

        if (dao.loginUser(username, password)) {

            JOptionPane.showMessageDialog(this,
                    "Welcome! Login successful.");

            dispose();

            SwingUtilities.invokeLater(
                    () -> new StudentManagementGUI());

        } else {

            JOptionPane.showMessageDialog(this,
                    "Invalid username or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }

    } finally {
        java.util.Arrays.fill(passwordChars, '\0');
        passwordField.setText("");
    }
}
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login());
    }
}
