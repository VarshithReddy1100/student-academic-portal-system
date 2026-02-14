package service;

import dao.StudentDAO;
import model.Student;

public class StudentService {

    private final StudentDAO dao = new StudentDAO();

    public Student login(String roll, String pass) {
        return dao.login(roll, pass);
    }

    public void viewMarks(int studentId) {
        dao.viewMarks(studentId);
    }

    public void viewAttendance(int studentId) {
        dao.viewAttendance(studentId);
    }

    public double calculateCGPA(int studentId) {
        return dao.calculateCGPA(studentId);
    }
}
