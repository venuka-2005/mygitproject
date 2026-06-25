/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.util.ArrayList;
import mygitproject.ClassSession;
import mygitproject.dao.ClassSessionDAO;

public class ClassSessionService {

    private final ClassSessionDAO classSessionDAO;

    public ClassSessionService() {
        this.classSessionDAO = new ClassSessionDAO();
    }

    public boolean addClassSession(ClassSession classSession) {
        if (classSession.getCourseId() <= 0) {
            return false;
        }

        if (classSession.getSubjectId() <= 0) {
            return false;
        }

        if (classSession.getLecturerId() <= 0) {
            return false;
        }

        if (classSession.getClassDate() == null) {
            return false;
        }

        if (classSession.getStartTime() == null || classSession.getEndTime() == null) {
            return false;
        }

        return classSessionDAO.addClassSession(classSession);
    }

    public ArrayList<ClassSession> getAllClassSessions() {
        return classSessionDAO.getAllClassSessions();
    }

    public ArrayList<ClassSession> getClassSessionsByLecturer(int lecturerId) {
        if (lecturerId <= 0) {
            return new ArrayList<>();
        }

        return classSessionDAO.getClassSessionsByLecturer(lecturerId);
    }

    public boolean updateClassSession(ClassSession classSession) {
        if (classSession.getClassId() <= 0) {
            return false;
        }

        return classSessionDAO.updateClassSession(classSession);
    }

    public boolean deleteClassSession(int classId) {
        if (classId <= 0) {
            return false;
        }

        return classSessionDAO.deleteClassSession(classId);
    }
}
