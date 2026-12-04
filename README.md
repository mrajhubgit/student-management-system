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
- Search students by ID or name.

### Dashboard
- Total students count.
- Total courses count.
- Database connection status.
- Automatic database status refresh.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Java Swing | Desktop user interface |
| JDBC | Database connectivity |
| MySQL 8 | Data storage |
| Maven | Build and dependency management |
| BCrypt | Password hashing |
| Jakarta Mail / Angus Mail | Email integration dependency for future use |

The Maven compiler is configured for Java 17 or later.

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

Open:

`src/main/java/com/anuj/studentmanagement/DBConnection.java`

Check the database URL and username.

The database password is read from the `DB_PASSWORD` environment variable.

For PowerShell, set it in your current terminal session:

```powershell
$env:DB_PASSWORD = "your_mysql_password"
```

Replace the example value with your own local MySQL password. Never commit your password to GitHub.

## Build and Run

Open PowerShell in the project folder (the folder containing `pom.xml`).

### 1. Compile the project

```powershell
mvn clean compile
```

### 2. Generate the dependency classpath

```powershell
mvn dependency:build-classpath "-Dmdep.outputFile=classpath.txt"
```

### 3. Run the application

Run these as two separate PowerShell commands:

```powershell
$cp = (Get-Content .\classpath.txt -Raw).Trim()
```

```powershell
java -cp "target\classes;$cp" com.anuj.studentmanagement.Login
```

## Project Structure

```text
student-management-system/
│
├── database/
│   └── schema.sql
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── anuj/
│                   └── studentmanagement/
│                       ├── App.java
│                       ├── Student.java
│                       ├── DBConnection.java
│                       ├── StudentManagementGUI.java
│                       ├── Login.java
│                       ├── UserDAO.java
│                       ├── Register.java
│                       ├── EmailService.java
│                       ├── OTPService.java
│                       ├── ForgotPassword.java
│                       └── GmailTest.java
│
├── classpath.txt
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
- Database passwords should be kept in environment variables.
- Never upload passwords, API keys, or other credentials to GitHub.
- A production version should use a properly secured email-based OTP system, request rate limits, and additional account-recovery protections.

## Future Improvements

- Implement real email-based OTP verification.
- Add role-based access for administrators.
- Add student profile photos.
- Export student records to PDF or Excel.
- Improve input validation and automated testing.

## Author

**Anuj Tiwari**

Computer Science and Engineering Student

T. John Institute of Technology, Bengaluru
