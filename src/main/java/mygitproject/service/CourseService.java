/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.util.ArrayList;
import mygitproject.Course;
import mygitproject.dao.CourseDAO;

public class CourseService {

    private final CourseDAO courseDAO;

    public CourseService() {
        this.courseDAO = new CourseDAO();
    }

    public boolean addCourse(Course course) {
        if (course.getCourseCode() == null || course.getCourseCode().trim().isEmpty()) {
            return false;
        }

        if (course.getCourseName() == null || course.getCourseName().trim().isEmpty()) {
            return false;
        }

        return courseDAO.addCourse(course);
    }

    public ArrayList<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public boolean updateCourse(Course course) {
        if (course.getCourseId() <= 0) {
            return false;
        }

        return courseDAO.updateCourse(course);
    }

    public boolean deleteCourse(int courseId) {
        if (courseId <= 0) {
            return false;
        }

        return courseDAO.deleteCourse(courseId);
    }
}
