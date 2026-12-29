package com.anuj.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * All database access for student records, shared by the Swing GUI
 * and the console app so the SQL lives in exactly one place.
 */
public class StudentDAO {

    /** Lets tests supply their own database connections. */
    @FunctionalInterface
    public interface ConnectionProvider {
        Connection get() throws SQLException;
    }

    private final ConnectionProvider connectionProvider;

    public StudentDAO() {
        this(DBConnection::getConnection);
    }

    public StudentDAO(ConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    public boolean addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (id, name, course) VALUES (?, ?, ?)";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getCourse());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT id, name, course FROM students ORDER BY id";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return readStudents(rs);
        }
    }

    /**
     * Searches by student ID or name. A blank keyword returns every
     * student, which makes the GUI's Refresh and Search behave the
     * same way.
     */
    public List<Student> searchStudents(String keyword) throws SQLException {
        if (keyword == null || keyword.isBlank()) {
            return getAllStudents();
        }

        // LOWER(...) keeps name search case-insensitive on every
        // database, not only where the collation happens to be.
        String sql = "SELECT id, name, course FROM students WHERE "
                + "CAST(id AS CHAR(20)) LIKE ? ESCAPE '!' "
                + "OR LOWER(name) LIKE ? ESCAPE '!' "
                + "ORDER BY id";
        String pattern = "%" + escapeLike(
                keyword.trim().toLowerCase(java.util.Locale.ROOT)) + "%";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                return readStudents(rs);
            }
        }
    }

    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET name = ?, course = ? WHERE id = ?";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getCourse());
            ps.setInt(3, student.getId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {
        Validation.requirePositiveStudentId(id);

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public int countStudents() throws SQLException {
        return count("SELECT COUNT(*) FROM students");
    }

    public int countDistinctCourses() throws SQLException {
        return count("SELECT COUNT(DISTINCT course) FROM students");
    }

    private int count(String sql) throws SQLException {
        try (Connection con = connectionProvider.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    private List<Student> readStudents(ResultSet rs) throws SQLException {
        List<Student> students = new ArrayList<>();
        while (rs.next()) {
            students.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("course")));
        }
        return students;
    }

    /** Escapes LIKE wildcards so a search for "%" stays literal. */
    private static String escapeLike(String text) {
        return text.replace("!", "!!")
                .replace("%", "!%")
                .replace("_", "!_");
    }
}
