# Student Attendance Management System

## Project Overview

The Student Attendance Management System is a Java desktop application developed for managing student attendance in an educational institution. The system allows administrators to manage courses, subjects, students, lecturers, and class schedules. Lecturers can mark student attendance for class sessions, and users can view attendance reports using different filters.

This project was developed using object-oriented programming principles and a layered architecture.

## Main Features

* User login with role-based access control
* Admin dashboard
* Lecturer dashboard
* Course management
* Subject management
* Student management
* Lecturer management
* Class scheduling
* Attendance marking
* Attendance reports

## User Roles

### Admin

The admin has access to:

* Course management
* Subject management
* Student management
* Lecturer management
* Class scheduling
* Attendance reports

### Lecturer

The lecturer has access to:

* Class viewing
* Attendance marking
* Attendance reports

## Technologies Used

* Java
* JavaFX
* JDBC
* MySQL
* Maven
* NetBeans IDE
* MySQL Workbench

## Database

Database name:

```sql
sams_db
```

The database contains the following main tables:

* users
* courses
* subjects
* students
* lecturers
* lecturer_subjects
* class_sessions
* attendance

## Setup Instructions

### 1. Import the Database

Open MySQL Workbench and run the SQL script file:

```text
sams_database.sql
```

This will create the `sams_db` database, required tables, and sample data.

### 2. Open the Project

Open the project in NetBeans.

### 3. Check Database Connection

Open:

```text
DatabaseConfig.java
```

Check that the MySQL username and password are correct:

```java
private static final String URL = "jdbc:mysql://localhost:3306/sams_db";
private static final String USERNAME = "root";
private static final String PASSWORD = "";
```

If your MySQL root account has a password, update the password value.

### 4. Run the Project

Right-click the project and select:

```text
Run Maven → Other Goals
```

Enter:

```text
javafx:run
```

Then click Run.

## Default Login Credentials

### Admin Login

```text
Username: admin
Password: admin123
```

### Lecturer Login

```text
Username: lecturer1
Password: lecturer123
```

## Project Architecture

The project follows a layered architecture.

### Model Layer

Contains entity classes such as:

* User
* Course
* Subject
* Student
* Lecturer
* ClassSession
* Attendance

### DAO Layer

Handles database operations using JDBC.

Examples:

* UserDAO
* CourseDAO
* StudentDAO
* LecturerDAO
* SubjectDAO
* ClassSessionDAO
* AttendanceDAO

### Service Layer

Handles business logic and validation.

Examples:

* AuthService
* CourseService
* StudentService
* LecturerService
* SubjectService
* ClassSessionService
* AttendanceService

### UI Layer

Contains JavaFX user interface classes.

Examples:

* LoginApp
* AdminDashboard
* LecturerDashboard
* CourseManagementView
* StudentManagementView
* LecturerManagementView
* SubjectManagementView
* ClassSchedulingView
* AttendanceMarkingView
* AttendanceReportsView

## Screenshots

Add screenshots of the following screens before final submission:

* Login screen
* Admin dashboard
* Course management
* Student management
* Attendance marking
* Attendance reports

## Notes

This project was developed for Object-Oriented Programming coursework. External tools and references used during development should be acknowledged according to the coursework guidelines.

