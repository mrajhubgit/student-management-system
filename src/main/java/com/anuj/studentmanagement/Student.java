package com.anuj.studentmanagement;

import java.util.Objects;

/**
 * A student record. The constructor and setters validate their input,
 * so a {@code Student} instance always holds a positive ID and
 * non-blank, trimmed name and course values.
 */
public class Student {

    private final int id;
    private String name;
    private String course;

    public Student(int id, String name, String course) {
        this.id = Validation.requirePositiveStudentId(id);
        this.name = Validation.normalizeStudentName(name);
        this.course = Validation.normalizeCourse(course);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = Validation.normalizeStudentName(name);
    }

    public void setCourse(String course) {
        this.course = Validation.normalizeCourse(course);
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("----------------------");
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Student student)) {
            return false;
        }
        return id == student.id
                && name.equals(student.name)
                && course.equals(student.course);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, course);
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name
                + "', course='" + course + "'}";
    }
}
