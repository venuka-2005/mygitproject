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
import java.sql.Time;
import java.util.ArrayList;
import mygitproject.ClassSession;

public class ClassSessionDAO {

    public boolean addClassSession(ClassSession classSession) {
        String sql = "INSERT INTO class_sessions "
                + "(course_id, subject_id, lecturer_id, class_date, start_time, end_time, location) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, classSession.getCourseId());
            statement.setInt(2, classSession.getSubjectId());
            statement.setInt(3, classSession.getLecturerId());
            statement.setDate(4, classSession.getClassDate());
            statement.setTime(5, classSession.getStartTime());
            statement.setTime(6, classSession.getEndTime());
            statement.setString(7, classSession.getLocation());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add class session error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<ClassSession> getAllClassSessions() {
        ArrayList<ClassSession> classSessions = new ArrayList<>();
        String sql = "SELECT * FROM class_sessions";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                ClassSession classSession = new ClassSession();
                classSession.setClassId(resultSet.getInt("class_id"));
                classSession.setCourseId(resultSet.getInt("course_id"));
                classSession.setSubjectId(resultSet.getInt("subject_id"));
                classSession.setLecturerId(resultSet.getInt("lecturer_id"));
                classSession.setClassDate(resultSet.getDate("class_date"));
                classSession.setStartTime(resultSet.getTime("start_time"));
                classSession.setEndTime(resultSet.getTime("end_time"));
                classSession.setLocation(resultSet.getString("location"));

                classSessions.add(classSession);
            }

        } catch (SQLException e) {
            System.out.println("Get class sessions error: " + e.getMessage());
        }

        return classSessions;
    }

    public ArrayList<ClassSession> getClassSessionsByLecturer(int lecturerId) {
        ArrayList<ClassSession> classSessions = new ArrayList<>();
        String sql = "SELECT * FROM class_sessions WHERE lecturer_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, lecturerId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                ClassSession classSession = new ClassSession();
                classSession.setClassId(resultSet.getInt("class_id"));
                classSession.setCourseId(resultSet.getInt("course_id"));
                classSession.setSubjectId(resultSet.getInt("subject_id"));
                classSession.setLecturerId(resultSet.getInt("lecturer_id"));
                classSession.setClassDate(resultSet.getDate("class_date"));
                classSession.setStartTime(resultSet.getTime("start_time"));
                classSession.setEndTime(resultSet.getTime("end_time"));
                classSession.setLocation(resultSet.getString("location"));

                classSessions.add(classSession);
            }

        } catch (SQLException e) {
            System.out.println("Get lecturer class sessions error: " + e.getMessage());
        }

        return classSessions;
    }

    public boolean updateClassSession(ClassSession classSession) {
        String sql = "UPDATE class_sessions SET course_id = ?, subject_id = ?, lecturer_id = ?, "
                + "class_date = ?, start_time = ?, end_time = ?, location = ? WHERE class_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, classSession.getCourseId());
            statement.setInt(2, classSession.getSubjectId());
            statement.setInt(3, classSession.getLecturerId());
            statement.setDate(4, classSession.getClassDate());
            statement.setTime(5, classSession.getStartTime());
            statement.setTime(6, classSession.getEndTime());
            statement.setString(7, classSession.getLocation());
            statement.setInt(8, classSession.getClassId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update class session error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteClassSession(int classId) {
        String sql = "DELETE FROM class_sessions WHERE class_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, classId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete class session error: " + e.getMessage());
            return false;
        }
    }
}
