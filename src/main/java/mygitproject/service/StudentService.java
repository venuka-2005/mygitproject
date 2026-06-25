/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.util.ArrayList;
import mygitproject.Student;
import mygitproject.dao.StudentDAO;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public boolean addStudent(Student student) {
        if (student.getRegistrationNumber() == null || student.getRegistrationNumber().trim().isEmpty()) {
            return false;
        }

        if (student.getFullName() == null || student.getFullName().trim().isEmpty()) {
            return false;
        }

        if (student.getCourseId() <= 0) {
            return false;
        }

        return studentDAO.addStudent(student);
    }

    public ArrayList<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public boolean updateStudent(Student student) {
        if (student.getStudentId() <= 0) {
            return false;
        }

        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int studentId) {
        if (studentId <= 0) {
            return false;
        }

        return studentDAO.deleteStudent(studentId);
    }
}
