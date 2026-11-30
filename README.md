# Student Management System

A desktop-based Student Management System built with **Java**, **Swing**, **JDBC**, **MySQL**, and **Maven**. The application provides a login and registration flow, password recovery demo, and a dashboard for managing student records.

## Features

- User registration with username, email, and password.
- Login with BCrypt password-hash verification.
- Show/hide password option on the login screen.
- Forgot-password workflow with a **demo OTP** (displayed in the application; it is not emailed).
- Add, view, search, update, and delete student records.
- Dashboard with student/course statistics and database connection status.
- MySQL database integration using JDBC.

## Technology Stack

- Java (project configured to compile for Java 17)
- Java Swing
- JDBC
- MySQL 8
- Maven
- BCrypt (jBCrypt)
- Jakarta Mail / Angus Mail dependency (email delivery is not currently enabled in the demo password-reset flow)

## Prerequisites

Install the following before running the project:

- JDK 17 or later
- Apache Maven
- MySQL Server 8 or compatible
- Git

## Database Setup

1. Start MySQL.
2. Open MySQL Workbench or the MySQL command-line client.
3. Run the SQL script in [database/schema.sql](database/schema.sql).
4. Configure your local database connection in `DBConnection.java`.

**Security note:** Do not commit database passwords, email credentials, app passwords, or other secrets. Before publishing your own code, move credentials out of source files and use environment variables or a secure configuration method.

## Build and Run

From the project root (the folder containing `pom.xml`), run:

```powershell
mvn clean compile
```

Build the runtime classpath:

```powershell
mvn dependency:build-classpath "-Dmdep.outputFile=classpath.txt"
```

Run the login screen on Windows PowerShell:

```powershell
$cp = (Get-Content .\classpath.txt -Raw).Trim()
java -cp "target\classes;$cp" com.anuj.studentmanagement.Login
```

## Project Structure

```text
student-management-system/
├── database/
│   └── schema.sql
├── src/
│   └── main/
│       └── java/
│           └── com/anuj/studentmanagement/
│               ├── App.java
│               ├── Student.java
│               ├── DBConnection.java
│               ├── StudentManagementGUI.java
│               ├── Login.java
│               ├── UserDAO.java
│               ├── Register.java
│               ├── EmailService.java
│               ├── OTPService.java
│               └── ForgotPassword.java
├── pom.xml
└── README.md
```

## Notes

- The password-reset OTP is currently a classroom/demo feature. It is shown in a dialog rather than sent to the registered email address.
- For production use, implement email verification, OTP rate limiting, secure configuration, and appropriate account-recovery protections.
- The exact source-file list may change as the project develops.

## Author

Anuj Tiwari
