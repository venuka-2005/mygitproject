/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject;

import java.sql.Timestamp;

public class Attendance {
    private int attendanceId;
    private int classId;
    private int studentId;
    private String status;
    private Timestamp markedAt;
    private String remarks;

    public Attendance() {
    }

    public Attendance(int attendanceId, int classId, int studentId,
                      String status, Timestamp markedAt, String remarks) {
        this.attendanceId = attendanceId;
        this.classId = classId;
        this.studentId = studentId;
        this.status = status;
        this.markedAt = markedAt;
        this.remarks = remarks;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getClassId() {
        return classId;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getMarkedAt() {
        return markedAt;
    }

    public void setMarkedAt(Timestamp markedAt) {
        this.markedAt = markedAt;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
