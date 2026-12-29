package com.anuj.studentmanagement;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Console version of the student management system. All database
 * work is delegated to {@link StudentDAO}, which it shares with the
 * Swing GUI.
 */
public class App {

    private static final StudentDAO studentDAO = new StudentDAO();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewStudents();
                    case 3 -> updateStudent();
                    case 4 -> deleteStudent();
                    case 5 -> System.out.println(
                            "Thank you for using the system!");
                    default -> System.out.println(
                            "Invalid choice! Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }

        } while (choice != 5);

        sc.close();
    }

    // ADD STUDENT
    static void addStudent() {
        try {
            System.out.print("Enter student ID: ");
            int id = Validation.parseStudentId(sc.nextLine());

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter course: ");
            String course = sc.nextLine();

            studentDAO.addStudent(new Student(id, name, course));
            System.out.println("Student added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // VIEW STUDENTS
    static void viewStudents() {
        try {
            List<Student> students = studentDAO.getAllStudents();

            System.out.println("\n========== STUDENT RECORDS ==========");

            if (students.isEmpty()) {
                System.out.println("No students found.");
                return;
            }

            for (Student student : students) {
                student.display();
            }

        } catch (SQLException e) {
            System.out.println("Error viewing students: " + e.getMessage());
        }
    }

    // UPDATE STUDENT
    static void updateStudent() {
        try {
            System.out.print("Enter student ID to update: ");
            int id = Validation.parseStudentId(sc.nextLine());

            System.out.print("Enter new name: ");
            String name = sc.nextLine();

            System.out.print("Enter new course: ");
            String course = sc.nextLine();

            boolean updated = studentDAO.updateStudent(
                    new Student(id, name, course));

            System.out.println(updated
                    ? "Student updated successfully!"
                    : "Student not found.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }

    // DELETE STUDENT
    static void deleteStudent() {
        try {
            System.out.print("Enter student ID to delete: ");
            int id = Validation.parseStudentId(sc.nextLine());

            boolean deleted = studentDAO.deleteStudent(id);

            System.out.println(deleted
                    ? "Student deleted successfully!"
                    : "Student not found.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}
