package com.anuj.studentmanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Exercises {@link StudentDAO} against an in-memory H2 database with
 * the same students table shape as database/schema.sql.
 */
class StudentDAOTest {

    private static final String URL =
            "jdbc:h2:mem:student_dao_test;DB_CLOSE_DELAY=-1";

    private StudentDAO dao;

    @BeforeEach
    void setUp() throws SQLException {
        try (Connection con = connect(); Statement stmt = con.createStatement()) {
            stmt.execute("DROP TABLE IF EXISTS students");
            stmt.execute("""
                    CREATE TABLE students (
                        id INT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        course VARCHAR(100) NOT NULL
                    )""");
        }
        dao = new StudentDAO(StudentDAOTest::connect);
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, "sa", "");
    }

    @Test
    void addsAndListsStudentsInIdOrder() throws SQLException {
        assertTrue(dao.addStudent(new Student(2, "Priya", "ECE")));
        assertTrue(dao.addStudent(new Student(1, "Anuj", "CSE")));

        assertEquals(
                List.of(new Student(1, "Anuj", "CSE"),
                        new Student(2, "Priya", "ECE")),
                dao.getAllStudents());
        assertEquals(2, dao.countStudents());
        assertEquals(2, dao.countDistinctCourses());
    }

    @Test
    void duplicateIdIsRejectedByTheDatabase() throws SQLException {
        dao.addStudent(new Student(1, "Anuj", "CSE"));

        assertThrows(SQLException.class,
                () -> dao.addStudent(new Student(1, "Other", "ECE")));
    }

    @Test
    void searchesByNameIdAndBlankKeyword() throws SQLException {
        dao.addStudent(new Student(101, "Anuj Tiwari", "CSE"));
        dao.addStudent(new Student(202, "Priya Sharma", "ECE"));

        assertEquals(1, dao.searchStudents("priya").size());
        assertEquals(1, dao.searchStudents("101").size());
        assertEquals(2, dao.searchStudents("  ").size());
        assertEquals(0, dao.searchStudents("nobody").size());
    }

    @Test
    void searchTreatsLikeWildcardsLiterally() throws SQLException {
        dao.addStudent(new Student(1, "Anuj", "CSE"));

        // "%" must not act as a match-everything wildcard.
        assertEquals(0, dao.searchStudents("%").size());
        assertEquals(0, dao.searchStudents("_").size());
    }

    @Test
    void updatesAndDeletesExistingStudentsOnly() throws SQLException {
        dao.addStudent(new Student(1, "Anuj", "CSE"));

        assertTrue(dao.updateStudent(new Student(1, "Anuj Tiwari", "CSE-AI")));
        assertEquals(new Student(1, "Anuj Tiwari", "CSE-AI"),
                dao.getAllStudents().get(0));

        assertFalse(dao.updateStudent(new Student(99, "Ghost", "CSE")));
        assertFalse(dao.deleteStudent(99));

        assertTrue(dao.deleteStudent(1));
        assertTrue(dao.getAllStudents().isEmpty());
    }
}
