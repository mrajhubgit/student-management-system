package com.anuj.studentmanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StudentManagementGUI extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JLabel totalStudents;
    private JLabel totalCourses;
    private final StudentDAO studentDAO = new StudentDAO();
    private JTextField searchField;
    private javax.swing.Timer databaseStatusTimer;

    private final Color NAVY = new Color(20, 32, 55);
    private final Color BLUE = new Color(45, 105, 220);
    private final Color BG = new Color(242, 245, 250);

    public StudentManagementGUI() {

        setTitle("Student Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);

        // LEFT SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(NAVY);
        sidebar.setPreferredSize(new Dimension(230, 700));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        JLabel logo = new JLabel("  SMS");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("  Student Portal");
        subtitle.setForeground(new Color(170, 185, 210));

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(55));

JButton dashboardButton = sidebarButton("Dashboard");
sidebar.add(dashboardButton);
sidebar.add(Box.createVerticalStrut(15));

JButton studentsButton = sidebarButton("Students");
sidebar.add(studentsButton);
sidebar.add(Box.createVerticalStrut(15));

JButton aboutButton = sidebarButton("About");
sidebar.add(aboutButton);

aboutButton.addActionListener(e -> {
    JOptionPane.showMessageDialog(
            this,
            "STUDENT MANAGEMENT SYSTEM\n\n" +
            "Developed using Java Swing and MySQL.\n\n" +
            "Features:\n" +
            "• Add Students\n" +
            "• Edit Student Details\n" +
            "• Delete Students\n" +
            "• Search Students\n" +
            "• Student Database Management\n\n" +
            "Developed by: Anuj Tiwari\n" +
            "T. John Institute of Technology",
            "About Project",
            JOptionPane.INFORMATION_MESSAGE
    );
});

sidebar.add(Box.createVerticalStrut(15));

JButton logoutButton = sidebarButton("Logout");
sidebar.add(logoutButton);

logoutButton.addActionListener(e -> {
    int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout",
            JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        dispose();
        new Login();
    }
});

        // MAIN AREA
        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(NAVY);

        JLabel welcome = new JLabel("Welcome to your student management portal");
        welcome.setFont(new Font("Arial", Font.PLAIN, 14));
        welcome.setForeground(Color.GRAY);

        JPanel headingPanel = new JPanel();
        headingPanel.setOpaque(false);
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(7));
        headingPanel.add(welcome);

        JButton addButton = new JButton("+ Add Student");
        styleButton(addButton);

        addButton.addActionListener(e -> addStudent());

        header.add(headingPanel, BorderLayout.WEST);
        header.add(addButton, BorderLayout.EAST);

        // STATISTICS CARD
        JPanel stats = new JPanel(new GridLayout(1, 3, 20, 0));
        stats.setOpaque(false);

        totalStudents = new JLabel("0");
        totalStudents.setFont(new Font("Arial", Font.BOLD, 32));
        totalStudents.setForeground(BLUE);

        stats.add(createCard("TOTAL STUDENTS", totalStudents));

totalCourses = new JLabel("0");
        totalCourses.setFont(new Font("Arial", Font.BOLD, 32));
        totalCourses.setForeground(BLUE);

        stats.add(createCard("TOTAL COURSES", totalCourses));

JLabel databaseStatus = new JLabel("Checking...");

databaseStatus.setFont(new Font("Arial", Font.BOLD, 22));
databaseStatus.setForeground(Color.GRAY);

stats.add(createCard("DATABASE STATUS", databaseStatus));

updateDatabaseStatus(databaseStatus);
databaseStatusTimer = new javax.swing.Timer(5000, e -> {
    updateDatabaseStatus(databaseStatus);
});

databaseStatusTimer.start();

        // STUDENT TABLE
        String[] columns = {"Student ID", "Student Name", "Course"};

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setSelectionForeground(NAVY);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(
                new Color(230, 237, 248));
        table.getTableHeader().setForeground(NAVY);
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel tablePanel = new JPanel(new BorderLayout(10, 15));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel tableTitle = new JLabel("Student Records");
        tableTitle.setFont(new Font("Arial", Font.BOLD, 20));
        tableTitle.setForeground(NAVY);

       JPanel tableHeader = new JPanel(new BorderLayout());
tableHeader.setOpaque(false);

searchField = new JTextField(15);
searchField.setToolTipText("Search by student name or ID");

JButton searchButton = new JButton("Search");
JButton refreshButton = new JButton("Refresh");

searchButton.addActionListener(e -> searchStudents());
refreshButton.addActionListener(e -> loadStudents());

JPanel searchPanel = new JPanel();
searchPanel.setOpaque(false);
searchPanel.add(searchField);
searchPanel.add(searchButton);
searchPanel.add(refreshButton);

tableHeader.add(tableTitle, BorderLayout.WEST);
tableHeader.add(searchPanel, BorderLayout.EAST);

        tablePanel.add(tableHeader, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        // EDIT AND DELETE BUTTONS
JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
actionPanel.setBackground(Color.WHITE);

JButton editButton = new JButton("Edit Student");
JButton deleteButton = new JButton("Delete Student");

editButton.setBackground(new Color(45, 105, 220));
editButton.setForeground(Color.WHITE);

deleteButton.setBackground(new Color(220, 65, 65));
deleteButton.setForeground(Color.WHITE);

editButton.setFocusPainted(false);
deleteButton.setFocusPainted(false);

actionPanel.add(editButton);
actionPanel.add(deleteButton);

tablePanel.add(actionPanel, BorderLayout.SOUTH);

editButton.addActionListener(e -> updateStudent());
deleteButton.addActionListener(e -> deleteStudent());

        JPanel center = new JPanel(new BorderLayout(0, 20));
        center.setOpaque(false);
        center.add(stats, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);

        // DASHBOARD NAVIGATION
dashboardButton.addActionListener(e -> {
    heading.setText("Dashboard");
    welcome.setText("Welcome to your student management portal");

    stats.setVisible(true);
    tablePanel.setVisible(true);

    center.revalidate();
    center.repaint();
});

// STUDENTS NAVIGATION
studentsButton.addActionListener(e -> {
    heading.setText("Students");
    welcome.setText("Manage your student records");

    stats.setVisible(false);
    tablePanel.setVisible(true);

    center.revalidate();
    center.repaint();
});

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(main, BorderLayout.CENTER);

        loadStudents();
        addWindowListener(new java.awt.event.WindowAdapter() {
    @Override
    public void windowClosed(java.awt.event.WindowEvent e) {
        if (databaseStatusTimer != null) {
            databaseStatusTimer.stop();
        }
    }
});
        setVisible(true);
    }

    private JButton sidebarButton(String text) {
        JButton button = new JButton("   " + text);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(Color.WHITE);
        button.setBackground(NAVY);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setMaximumSize(new Dimension(190, 45));
        return button;
    }

    private JPanel createCard(String title, JLabel value) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(Color.GRAY);

        card.add(label);
        card.add(Box.createVerticalStrut(15));
        card.add(value);

        return card;
    }

    private void styleButton(JButton button) {
        button.setBackground(BLUE);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(150, 42));
    }

    private void loadStudents() {
        model.setRowCount(0);

        try {
            List<Student> students = studentDAO.getAllStudents();

            for (Student student : students) {
                addStudentRow(student);
            }

            totalStudents.setText(String.valueOf(students.size()));
            totalCourses.setText(String.valueOf(students.stream()
                    .map(Student::getCourse)
                    .distinct()
                    .count()));

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to load students: " + e.getMessage());
        }
    }

    private void addStudentRow(Student student) {
        model.addRow(new Object[]{
                student.getId(),
                student.getName(),
                student.getCourse()
        });
    }

    private void addStudent() {

        JTextField idField = new JTextField(15);
        JTextField nameField = new JTextField(15);
        JTextField courseField = new JTextField(15);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.add(new JLabel("Student ID:"));
        form.add(idField);
        form.add(new JLabel("Student Name:"));
        form.add(nameField);
        form.add(new JLabel("Course:"));
        form.add(courseField);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Add New Student",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            Student student = new Student(
                    Validation.parseStudentId(idField.getText()),
                    nameField.getText(),
                    courseField.getText());

            studentDAO.addStudent(student);

            JOptionPane.showMessageDialog(this,
                    "Student added successfully!");

            loadStudents();

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to add student: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
                () -> new StudentManagementGUI());
    }
private void searchStudents() {

    String keyword = searchField.getText().trim();

    if (keyword.isEmpty()) {
        loadStudents();
        return;
    }

    model.setRowCount(0);

    try {
        for (Student student : studentDAO.searchStudents(keyword)) {
            addStudentRow(student);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Search failed: " + e.getMessage());
    }
}
private void updateStudent() {

    int row = table.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a student first.");
        return;
    }

    int id = (int) model.getValueAt(row, 0);

    JTextField nameField = new JTextField(
            model.getValueAt(row, 1).toString());

    JTextField courseField = new JTextField(
            model.getValueAt(row, 2).toString());

    JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
    form.add(new JLabel("New Name:"));
    form.add(nameField);
    form.add(new JLabel("New Course:"));
    form.add(courseField);

    int result = JOptionPane.showConfirmDialog(
            this, form, "Edit Student",
            JOptionPane.OK_CANCEL_OPTION);

    if (result != JOptionPane.OK_OPTION) return;

    try {
        boolean updated = studentDAO.updateStudent(new Student(
                id, nameField.getText(), courseField.getText()));

        JOptionPane.showMessageDialog(this, updated
                ? "Student updated successfully!"
                : "Student not found.");

        loadStudents();

    } catch (IllegalArgumentException e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Unable to update student: " + e.getMessage());
    }
}
private void deleteStudent() {

    int row = table.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(this,
                "Please select a student first.");
        return;
    }

    int id = (int) model.getValueAt(row, 0);

    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete student ID " + id + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    try {
        boolean deleted = studentDAO.deleteStudent(id);

        JOptionPane.showMessageDialog(this, deleted
                ? "Student deleted successfully!"
                : "Student not found.");

        loadStudents();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Unable to delete student: " + e.getMessage());
    }
}
private void updateDatabaseStatus(JLabel statusLabel) {

    try (Connection con = DBConnection.getConnection()) {

        if (con != null && con.isValid(2)) {
            statusLabel.setText("Connected");
            statusLabel.setForeground(new Color(25, 160, 90));
        } else {
            statusLabel.setText("Disconnected");
            statusLabel.setForeground(Color.RED);
        }

    } catch (Exception e) {
        statusLabel.setText("Disconnected");
        statusLabel.setForeground(Color.RED);
    }
}
}


