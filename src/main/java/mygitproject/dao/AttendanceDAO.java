/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.dao;

import com.mycompany.mygitproject.DatabaseConfig;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import mygitproject.Attendance;

public class AttendanceDAO {

    public boolean markAttendance(Attendance attendance) {
        String sql = "INSERT INTO attendance (class_id, student_id, status, remarks) "
                + "VALUES (?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE status = VALUES(status), remarks = VALUES(remarks)";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, attendance.getClassId());
            statement.setInt(2, attendance.getStudentId());
            statement.setString(3, attendance.getStatus());
            statement.setString(4, attendance.getRemarks());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Mark attendance error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Attendance> getAllAttendance() {
        ArrayList<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT * FROM attendance";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(resultSet.getInt("attendance_id"));
                attendance.setClassId(resultSet.getInt("class_id"));
                attendance.setStudentId(resultSet.getInt("student_id"));
                attendance.setStatus(resultSet.getString("status"));
                attendance.setMarkedAt(resultSet.getTimestamp("marked_at"));
                attendance.setRemarks(resultSet.getString("remarks"));

                attendanceList.add(attendance);
            }

        } catch (SQLException e) {
            System.out.println("Get attendance error: " + e.getMessage());
        }

        return attendanceList;
    }

    public ArrayList<Attendance> getAttendanceByStudent(int studentId) {
        ArrayList<Attendance> attendanceList = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE student_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, studentId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(resultSet.getInt("attendance_id"));
                attendance.setClassId(resultSet.getInt("class_id"));
                attendance.setStudentId(resultSet.getInt("student_id"));
                attendance.setStatus(resultSet.getString("status"));
                attendance.setMarkedAt(resultSet.getTimestamp("marked_at"));
                attendance.setRemarks(resultSet.getString("remarks"));

                attendanceList.add(attendance);
            }

        } catch (SQLException e) {
            System.out.println("Get attendance by student error: " + e.getMessage());
        }

        return attendanceList;
    }

    public ArrayList<Attendance> getAttendanceByDateRange(Date startDate, Date endDate) {
        ArrayList<Attendance> attendanceList = new ArrayList<>();

        String sql = "SELECT a.* FROM attendance a "
                + "JOIN class_sessions cs ON a.class_id = cs.class_id "
                + "WHERE cs.class_date BETWEEN ? AND ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, startDate);
            statement.setDate(2, endDate);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(resultSet.getInt("attendance_id"));
                attendance.setClassId(resultSet.getInt("class_id"));
                attendance.setStudentId(resultSet.getInt("student_id"));
                attendance.setStatus(resultSet.getString("status"));
                attendance.setMarkedAt(resultSet.getTimestamp("marked_at"));
                attendance.setRemarks(resultSet.getString("remarks"));

                attendanceList.add(attendance);
            }

        } catch (SQLException e) {
            System.out.println("Get attendance by date range error: " + e.getMessage());
        }

        return attendanceList;
    }

    public ArrayList<Attendance> getAttendanceBySubject(int subjectId) {
        ArrayList<Attendance> attendanceList = new ArrayList<>();

        String sql = "SELECT a.* FROM attendance a "
                + "JOIN class_sessions cs ON a.class_id = cs.class_id "
                + "WHERE cs.subject_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, subjectId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(resultSet.getInt("attendance_id"));
                attendance.setClassId(resultSet.getInt("class_id"));
                attendance.setStudentId(resultSet.getInt("student_id"));
                attendance.setStatus(resultSet.getString("status"));
                attendance.setMarkedAt(resultSet.getTimestamp("marked_at"));
                attendance.setRemarks(resultSet.getString("remarks"));

                attendanceList.add(attendance);
            }

        } catch (SQLException e) {
            System.out.println("Get attendance by subject error: " + e.getMessage());
        }

        return attendanceList;
    }

    public boolean deleteAttendance(int attendanceId) {
        String sql = "DELETE FROM attendance WHERE attendance_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, attendanceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete attendance error: " + e.getMessage());
            return false;
        }
    }
}
