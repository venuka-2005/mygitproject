# Student Attendance Management System

## Project Overview

Student Attendance Management System is a Java desktop application developed for Object-Oriented Programming coursework. The system helps an educational institution manage courses, subjects, students, lecturers, class schedules, attendance marking, and attendance reports.

The project uses object-oriented programming concepts and a layered architecture.

## Features

* Login with role-based access
* Admin dashboard
* Lecturer dashboard
* Course management
* Subject management
* Student management
* Lecturer management
* Class scheduling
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

Run the provided SQL script in MySQL Workbench before running the application.

Database connection settings:

```java
URL: jdbc:mysql://localhost:3306/sams_db
Username: root
Password: 123123
```

## How to Run

1. Open MySQL Workbench.
2. Run the `sams_database.sql` file.
3. Open the project in NetBeans.
4. Check `DatabaseConfig.java` and confirm the database password is `123123`.
5. Right-click the project.
6. Select `Run Maven → Other Goals`.
7. Type:

```text
javafx:run
```

8. Click Run.

## Default Login Credentials

### Admin

```text
Username: admin
Password: admin123
```

### Lecturer

```text
Username: lecturer1
Password: lecturer123
```

## Project Structure

```text
model    - Entity classes
dao      - Database access classes
service  - Business logic classes
ui       - JavaFX user interface classes
```

## Main Classes

* `LoginApp`
* `AdminDashboard`
* `LecturerDashboard`
* `CourseManagementView`
* `SubjectManagementView`
* `StudentManagementView`
* `LecturerManagementView`
* `ClassSchedulingView`
* `AttendanceMarkingView`
* `AttendanceReportsView`

## Author

Venuka Silva
