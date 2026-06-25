/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject;

import java.util.ArrayList;
import mygitproject.service.AuthService;
import mygitproject.service.CourseService;
import mygitproject.service.StudentService;

public class TestApp {

    public static void main(String[] args) {

        // Test login
        AuthService authService = new AuthService();

        User user = authService.login("admin", "admin123");

        if (user != null) {
            System.out.println("Login successful!");
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());
        } else {
            System.out.println("Login failed!");
        }

        System.out.println("--------------------------------");

        // Test course list
        CourseService courseService = new CourseService();
        ArrayList<Course> courses = courseService.getAllCourses();

        System.out.println("Courses:");
        for (Course course : courses) {
            System.out.println(course.getCourseId() + " - " 
                    + course.getCourseCode() + " - " 
                    + course.getCourseName());
        }

        System.out.println("--------------------------------");

        // Test student list
        StudentService studentService = new StudentService();
        ArrayList<Student> students = studentService.getAllStudents();

        System.out.println("Students:");
        for (Student student : students) {
            System.out.println(student.getStudentId() + " - " 
                    + student.getRegistrationNumber() + " - " 
                    + student.getFullName());
        }
    }
}