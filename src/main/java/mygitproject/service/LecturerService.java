/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.util.ArrayList;
import mygitproject.Lecturer;
import mygitproject.dao.LecturerDAO;

public class LecturerService {

    private final LecturerDAO lecturerDAO;

    public LecturerService() {
        this.lecturerDAO = new LecturerDAO();
    }

    public boolean addLecturer(Lecturer lecturer) {
        if (lecturer.getFullName() == null || lecturer.getFullName().trim().isEmpty()) {
            return false;
        }

        return lecturerDAO.addLecturer(lecturer);
    }

    public ArrayList<Lecturer> getAllLecturers() {
        return lecturerDAO.getAllLecturers();
    }

    public boolean updateLecturer(Lecturer lecturer) {
        if (lecturer.getLecturerId() <= 0) {
            return false;
        }

        return lecturerDAO.updateLecturer(lecturer);
    }

    public boolean deleteLecturer(int lecturerId) {
        if (lecturerId <= 0) {
            return false;
        }

        return lecturerDAO.deleteLecturer(lecturerId);
    }
}