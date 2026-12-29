CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

-- Note: CREATE TABLE IF NOT EXISTS only shapes new installations.
-- Existing databases keep their current tables; the application
-- enforces the same rules through input validation.
CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL,
    CONSTRAINT chk_students_positive_id CHECK (id > 0),
    INDEX idx_students_name (name),
    INDEX idx_students_course (course)
);

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
