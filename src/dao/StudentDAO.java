package dao;

import db.DBConnection;
import model.Student;
import util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // =====================================
    // LOGIN (Secure - SHA256)
    // =====================================
    public Student login(String rollNumber, String password) {

        String sql = "SELECT * FROM students WHERE roll_number=? AND password=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) {
                System.out.println("Database connection failed.");
                return null;
            }

            ps.setString(1, rollNumber);
            ps.setString(2, PasswordUtil.hashPassword(password));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getInt("id"),
                        rs.getString("roll_number"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getInt("year")
                );
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return null;
    }

    // =====================================
    // VIEW MARKS
    // =====================================
    public void viewMarks(int studentId) {

        String sql = """
                SELECT s.subject_name, s.credits,
                       m.internal_marks, m.external_marks,
                       m.total_marks, m.grade
                FROM marks m
                JOIN subjects s ON m.subject_id = s.id
                WHERE m.student_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n=================================================");
            System.out.printf("%-20s %-8s %-8s %-8s %-8s %-5s%n",
                    "Subject", "Credits", "Internal", "External", "Total", "Grade");
            System.out.println("=================================================");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.printf("%-20s %-8d %-8d %-8d %-8d %-5s%n",
                        rs.getString("subject_name"),
                        rs.getInt("credits"),
                        rs.getInt("internal_marks"),
                        rs.getInt("external_marks"),
                        rs.getInt("total_marks"),
                        rs.getString("grade"));
            }

            if (!found) {
                System.out.println("No marks available.");
            }

        } catch (Exception e) {
            System.out.println("Error fetching marks: " + e.getMessage());
        }
    }

    // =====================================
    // VIEW ATTENDANCE
    // =====================================
    public void viewAttendance(int studentId) {

        String sql = """
                SELECT s.subject_name,
                       a.total_classes,
                       a.attended_classes,
                       a.percentage
                FROM attendance a
                JOIN subjects s ON a.subject_id = s.id
                WHERE a.student_id = ?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n=================================================");
            System.out.printf("%-20s %-10s %-10s %-10s%n",
                    "Subject", "Total", "Attended", "Percent");
            System.out.println("=================================================");

            boolean found = false;

            while (rs.next()) {
                found = true;

                double percentage = rs.getDouble("percentage");

                System.out.printf("%-20s %-10d %-10d %-10.2f%n",
                        rs.getString("subject_name"),
                        rs.getInt("total_classes"),
                        rs.getInt("attended_classes"),
                        percentage);

                if (percentage < 75) {
                    System.out.println("⚠ Warning: Attendance below 75%");
                }
            }

            if (!found) {
                System.out.println("No attendance records found.");
            }

        } catch (Exception e) {
            System.out.println("Error fetching attendance: " + e.getMessage());
        }
    }

    // =====================================
    // CALCULATE CGPA (Credit Based)
    // =====================================
    public double calculateCGPA(int studentId) {

        String sql = """
                SELECT s.credits, m.total_marks
                FROM marks m
                JOIN subjects s ON m.subject_id = s.id
                WHERE m.student_id = ?
                """;

        double totalCreditPoints = 0;
        double totalCredits = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int credits = rs.getInt("credits");
                int marks = rs.getInt("total_marks");

                double gradePoint = getGradePoint(marks);

                totalCreditPoints += gradePoint * credits;
                totalCredits += credits;
            }

        } catch (Exception e) {
            System.out.println("CGPA calculation error: " + e.getMessage());
        }

        if (totalCredits == 0) return 0.0;

        return totalCreditPoints / totalCredits;
    }

    // =====================================
    // GRADE POINT LOGIC
    // =====================================
    private double getGradePoint(int marks) {

        if (marks >= 90) return 10;
        else if (marks >= 80) return 9;
        else if (marks >= 70) return 8;
        else if (marks >= 60) return 7;
        else if (marks >= 50) return 6;
        else return 0;
    }
}
