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
import mygitproject.Lecturer;

public class LecturerDAO {

    public boolean addLecturer(Lecturer lecturer) {
        String sql = "INSERT INTO lecturers (full_name, email, phone, user_id) VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lecturer.getFullName());
            statement.setString(2, lecturer.getEmail());
            statement.setString(3, lecturer.getPhone());
            statement.setInt(4, lecturer.getUserId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Add lecturer error: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Lecturer> getAllLecturers() {
        ArrayList<Lecturer> lecturers = new ArrayList<>();
        String sql = "SELECT * FROM lecturers";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Lecturer lecturer = new Lecturer();
                lecturer.setLecturerId(resultSet.getInt("lecturer_id"));
                lecturer.setFullName(resultSet.getString("full_name"));
                lecturer.setEmail(resultSet.getString("email"));
                lecturer.setPhone(resultSet.getString("phone"));
                lecturer.setUserId(resultSet.getInt("user_id"));

                lecturers.add(lecturer);
            }

        } catch (SQLException e) {
            System.out.println("Get lecturers error: " + e.getMessage());
        }

        return lecturers;
    }

    public boolean updateLecturer(Lecturer lecturer) {
        String sql = "UPDATE lecturers SET full_name = ?, email = ?, phone = ?, user_id = ? WHERE lecturer_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lecturer.getFullName());
            statement.setString(2, lecturer.getEmail());
            statement.setString(3, lecturer.getPhone());
            statement.setInt(4, lecturer.getUserId());
            statement.setInt(5, lecturer.getLecturerId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Update lecturer error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteLecturer(int lecturerId) {
        String sql = "DELETE FROM lecturers WHERE lecturer_id = ?";

        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, lecturerId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Delete lecturer error: " + e.getMessage());
            return false;
        }
    }
}