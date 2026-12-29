package com.anuj.studentmanagement;

import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Shared input validation for the GUI, console app and DAOs.
 *
 * <p>Every method either returns a normalised value (trimmed, and for
 * email addresses also lower-cased) or throws
 * {@link IllegalArgumentException} with a message that is safe to show
 * to the user.
 */
public final class Validation {

    public static final int MAX_NAME_LENGTH = 100;
    public static final int MAX_COURSE_LENGTH = 100;
    public static final int MAX_EMAIL_LENGTH = 150;
    public static final int MIN_PASSWORD_LENGTH = 8;

    /** BCrypt only uses the first 72 bytes of a password. */
    public static final int MAX_PASSWORD_LENGTH = 72;

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern USERNAME_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._-]{3,50}$");

    private Validation() {
    }

    public static int requirePositiveStudentId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Student ID must be a positive number.");
        }
        return id;
    }

    public static int parseStudentId(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Please enter a student ID.");
        }
        try {
            return requirePositiveStudentId(Integer.parseInt(text.trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Student ID must be a positive number.");
        }
    }

    public static String normalizeRequiredText(
            String value, String fieldName, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Please enter the " + fieldName + ".");
        }
        String normalized = value.trim();
        if (normalized.length() > maxLength) {
            throw new IllegalArgumentException(
                    "The " + fieldName + " must be at most "
                            + maxLength + " characters.");
        }
        return normalized;
    }

    public static String normalizeStudentName(String name) {
        return normalizeRequiredText(name, "student name", MAX_NAME_LENGTH);
    }

    public static String normalizeCourse(String course) {
        return normalizeRequiredText(course, "course", MAX_COURSE_LENGTH);
    }

    public static String normalizeEmail(String email) {
        String normalized = normalizeRequiredText(
                email, "email address", MAX_EMAIL_LENGTH)
                .toLowerCase(Locale.ROOT);
        if (!EMAIL_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address.");
        }
        return normalized;
    }

    public static boolean isValidEmail(String email) {
        try {
            normalizeEmail(email);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static String normalizeUsername(String username) {
        String normalized = normalizeRequiredText(username, "username", 50);
        if (!USERNAME_PATTERN.matcher(normalized).matches()) {
            throw new IllegalArgumentException(
                    "Username must be 3-50 characters and use only "
                            + "letters, numbers, dots, underscores or hyphens.");
        }
        return normalized;
    }

    /**
     * Checks a new password. Passwords are deliberately not trimmed:
     * spaces the user typed are part of the password.
     */
    public static String validatePassword(String password) {
        if (password == null || password.length() < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must contain at least "
                            + MIN_PASSWORD_LENGTH + " characters.");
        }
        if (password.length() > MAX_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "Password must contain at most "
                            + MAX_PASSWORD_LENGTH + " characters.");
        }
        return password;
    }
}
