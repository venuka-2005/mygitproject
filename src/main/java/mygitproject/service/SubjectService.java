/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.service;

import java.util.ArrayList;
import mygitproject.Subject;
import mygitproject.dao.SubjectDAO;

public class SubjectService {

    private final SubjectDAO subjectDAO;

    public SubjectService() {
        this.subjectDAO = new SubjectDAO();
    }

    public boolean addSubject(Subject subject) {
        if (subject.getSubjectCode() == null || subject.getSubjectCode().trim().isEmpty()) {
            return false;
        }

        if (subject.getSubjectName() == null || subject.getSubjectName().trim().isEmpty()) {
            return false;
        }

        if (subject.getCourseId() <= 0) {
            return false;
        }

        return subjectDAO.addSubject(subject);
    }

    public ArrayList<Subject> getAllSubjects() {
        return subjectDAO.getAllSubjects();
    }

    public boolean updateSubject(Subject subject) {
        if (subject.getSubjectId() <= 0) {
            return false;
        }

        return subjectDAO.updateSubject(subject);
    }

    public boolean deleteSubject(int subjectId) {
        if (subjectId <= 0) {
            return false;
        }

        return subjectDAO.deleteSubject(subjectId);
    }
}
