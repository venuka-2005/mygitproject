/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.sql.Date;
import java.util.ArrayList;
import mygitproject.Attendance;
import mygitproject.dao.AttendanceDAO;

public class AttendanceService {

    private final AttendanceDAO attendanceDAO;

    public AttendanceService() {
        this.attendanceDAO = new AttendanceDAO();
    }

    public boolean markAttendance(Attendance attendance) {
        if (attendance.getClassId() <= 0) {
            return false;
        }

        if (attendance.getStudentId() <= 0) {
            return false;
        }

        if (attendance.getStatus() == null || attendance.getStatus().trim().isEmpty()) {
            return false;
        }

        return attendanceDAO.markAttendance(attendance);
    }

    public ArrayList<Attendance> getAllAttendance() {
        return attendanceDAO.getAllAttendance();
    }

    public ArrayList<Attendance> getAttendanceByStudent(int studentId) {
        if (studentId <= 0) {
            return new ArrayList<>();
        }

        return attendanceDAO.getAttendanceByStudent(studentId);
    }

    public ArrayList<Attendance> getAttendanceBySubject(int subjectId) {
        if (subjectId <= 0) {
            return new ArrayList<>();
        }

        return attendanceDAO.getAttendanceBySubject(subjectId);
    }

    public ArrayList<Attendance> getAttendanceByDateRange(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }

        return attendanceDAO.getAttendanceByDateRange(startDate, endDate);
    }

    public boolean deleteAttendance(int attendanceId) {
        if (attendanceId <= 0) {
            return false;
        }

        return attendanceDAO.deleteAttendance(attendanceId);
    }
}
