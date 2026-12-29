# Student Management System

A Java-based desktop application for managing student records using **Java Swing, JDBC, MySQL, and Maven**.

The application includes user registration, login, a demo password-recovery flow, and a dashboard for managing student information.

## Features

### User Authentication
- User registration with username, email, and password.
- Secure password hashing using BCrypt.
- Login with username and password.
- Show/hide password option.
- Forgot-password flow using a demo OTP.

### Student Management
- Add new student records.
- View all students.
- Update student details.
- Delete student records.
- Search students by ID or name (case-insensitive).
- Input validation for student ID, name, course, username, email, and password.

### Dashboard
- Total students count.
- Total courses count.
- Database connection status.
- Automatic database status refresh.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17+ | Application development |
| Java Swing | Desktop user interface |
| JDBC | Database connectivity |
| MySQL 8 | Data storage |
| Maven | Build and dependency management |
| BCrypt | Password hashing |
| Jakarta Mail / Angus Mail | Email integration dependency for future use |
| JUnit 5 + H2 | Automated tests (H2 is test-only) |

## Prerequisites

Install the following before running the project:

- JDK 17 or later
- Apache Maven
- MySQL Server 8
- Git

## Database Setup

1. Open MySQL Workbench.
2. Open the `database/schema.sql` file from this repository.
3. Execute the SQL script to create the database and tables.

### Database Configuration

The application reads its database settings from environment variables, so no credentials live in the source code:

| Variable | Required | Default |
|---|---|---|
| `DB_PASSWORD` | Yes | — |
| `DB_URL` | No | `jdbc:mysql://localhost:3306/student_management` |
| `DB_USER` | No | `root` |

For PowerShell, set them in your current terminal session:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
# Only needed if your setup differs from the defaults:
$env:DB_URL = "jdbc:mysql://localhost:3306/student_management"
$env:DB_USER = "root"
```

For bash/zsh:

```bash
export DB_PASSWORD="your_mysql_password"
```

See `.env.example` for the full list. Note that the app reads real environment variables; it does not load a `.env` file by itself. Never commit your password to GitHub.

## Build, Test and Run

Open a terminal in the project folder (the folder containing `pom.xml`).

### Run the tests

```powershell
mvn test
```

The tests cover input validation, the OTP rules, and the student DAO against an in-memory database, so they do not need MySQL running.

### Run the application

```powershell
mvn exec:java
```

### Build a runnable jar

```powershell
mvn package
java -jar target/student-management-system-1.1.0-SNAPSHOT.jar
```

The packaged jar includes its dependencies, so it can be copied to another machine that has Java 17+ and access to the MySQL database.

## Project Structure

```text
student-management-system/
│
├── database/
│   └── schema.sql
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── anuj/
│   │               └── studentmanagement/
│   │                   ├── App.java                  (console version)
│   │                   ├── Student.java
│   │                   ├── StudentDAO.java           (student SQL)
│   │                   ├── UserDAO.java              (account SQL)
│   │                   ├── Validation.java           (shared input checks)
│   │                   ├── DBConnection.java
│   │                   ├── StudentManagementGUI.java
│   │                   ├── Login.java
│   │                   ├── Register.java
│   │                   ├── EmailService.java
│   │                   ├── OTPService.java
│   │                   ├── ForgotPassword.java
│   │                   └── GmailTest.java
│   └── test/
│       └── java/
│           └── com/
│               └── anuj/
│                   └── studentmanagement/
│                       ├── ValidationTest.java
│                       ├── OTPServiceTest.java
│                       ├── StudentDAOTest.java
│                       └── DBConnectionTest.java
│
├── .env.example
├── pom.xml
└── README.md
```

`GmailTest.java` is an optional SMTP diagnostic class and is not required to launch the main application.

## Demo OTP Information

The current forgot-password feature uses **demo mode**.

- The OTP is displayed in an application popup.
- The OTP is not sent to the user's email.
- The OTP expires after five minutes.
- Verification attempts are limited.

This implementation is intended for demonstration and learning, not production account recovery.

## Security Notes

- Passwords are stored as BCrypt hashes.
- Database settings and passwords are read from environment variables.
- Never upload passwords, API keys, or other credentials to GitHub.
- A production version should use a properly secured email-based OTP system, request rate limits, and additional account-recovery protections.

## Future Improvements

- Implement real email-based OTP verification.
- Add role-based access for administrators.
- Add student profile photos.
- Export student records to PDF or Excel.

## Author

**Anuj Tiwari**

Computer Science and Engineering Student

T. John Institute of Technology, Bengaluru
