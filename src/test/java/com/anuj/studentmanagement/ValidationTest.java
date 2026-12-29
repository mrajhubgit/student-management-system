package com.anuj.studentmanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ValidationTest {

    @Test
    void parsesPositiveStudentId() {
        assertEquals(42, Validation.parseStudentId(" 42 "));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "0", "-3", "abc", "1.5"})
    void rejectsInvalidStudentIds(String text) {
        assertThrows(IllegalArgumentException.class,
                () -> Validation.parseStudentId(text));
    }

    @Test
    void studentTrimsNameAndCourse() {
        Student student = new Student(1, "  Anuj Tiwari  ", "  CSE ");

        assertEquals("Anuj Tiwari", student.getName());
        assertEquals("CSE", student.getCourse());
    }

    @Test
    void studentRejectsBlankFieldsAndBadId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student(0, "Anuj", "CSE"));
        assertThrows(IllegalArgumentException.class,
                () -> new Student(1, "   ", "CSE"));
        assertThrows(IllegalArgumentException.class,
                () -> new Student(1, "Anuj", null));
        assertThrows(IllegalArgumentException.class,
                () -> new Student(1, "x".repeat(101), "CSE"));
    }

    @Test
    void normalizesEmailToLowerCase() {
        assertEquals("anuj@example.com",
                Validation.normalizeEmail("  Anuj@Example.COM "));
        assertTrue(Validation.isValidEmail("a.b+tag@college.edu.in"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "not-an-email", "a@b", "a b@example.com",
            "@example.com", "anuj@"})
    void rejectsInvalidEmails(String email) {
        assertFalse(Validation.isValidEmail(email));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.normalizeEmail(email));
    }

    @Test
    void validatesUsername() {
        assertEquals("anuj.tiwari_1",
                Validation.normalizeUsername(" anuj.tiwari_1 "));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.normalizeUsername("ab"));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.normalizeUsername("anuj tiwari"));
    }

    @Test
    void validatesPasswordLength() {
        assertEquals("12345678", Validation.validatePassword("12345678"));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.validatePassword("short"));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.validatePassword(null));
        assertThrows(IllegalArgumentException.class,
                () -> Validation.validatePassword("x".repeat(73)));
    }
}
