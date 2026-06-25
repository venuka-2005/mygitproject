/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.dao;

import com.mycompany.mygitproject.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import mygitproject.Subject;

public class SubjectDAO {

    public boolean addSubject(Subject subject) {
        String sql = "INSERT INTO subjects (subject_code, subject_name, course_id) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, subject.getSubjectCode());
            statement.setString(2, subject.getSubjectName());
            statement.setInt(3, subject.getCourseId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add subject error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Subject> getAllSubjects() {
        ArrayList<Subject> subjects = new ArrayList<>();
        String sql = "SELECT * FROM subjects";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Subject subject = new Subject();
                subject.setSubjectId(resultSet.getInt("subject_id"));
                subject.setSubjectCode(resultSet.getString("subject_code"));
                subject.setSubjectName(resultSet.getString("subject_name"));
                subject.setCourseId(resultSet.getInt("course_id"));

                subjects.add(subject);
            }

        } catch (SQLException e) {
            System.out.println("Get subjects error: " + e.getMessage());
        }

        return subjects;
    }

    public boolean updateSubject(Subject subject) {
        String sql = "UPDATE subjects SET subject_code = ?, subject_name = ?, course_id = ? WHERE subject_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, subject.getSubjectCode());
            statement.setString(2, subject.getSubjectName());
            statement.setInt(3, subject.getCourseId());
            statement.setInt(4, subject.getSubjectId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update subject error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteSubject(int subjectId) {
        String sql = "DELETE FROM subjects WHERE subject_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, subjectId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete subject error: " + e.getMessage());
            return false;
        }
    }
}
