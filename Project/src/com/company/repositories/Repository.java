package com.company.repositories;

import com.company.data.DatabaseConnection;
import java.sql.*;

public class Repository {

    // =============================
    // STUDENTS
    // =============================

    public void insertStudent(String firstName, String lastName, String email) throws SQLException {
        String sql = "INSERT INTO students (first_name, last_name, email) VALUES (?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, firstName);
        ps.setString(2, lastName);
        ps.setString(3, email);

        ps.executeUpdate();
        ps.close();
    }

    public boolean checkEmailExists(String email) throws SQLException {
        String sql = "SELECT id FROM students WHERE email = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();

        boolean exists = rs.next();
        rs.close();
        ps.close();
        return exists;
    }

    public ResultSet getAllStudents() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        Statement st = conn.createStatement();
        return st.executeQuery("SELECT * FROM students");
    }

    // =============================
    // COURSES
    // =============================

    public ResultSet getAllCourses() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        Statement st = conn.createStatement();
        return st.executeQuery("SELECT id, course_name, credits, teacher_id FROM courses");
    }

    public boolean courseExists(int courseId) throws SQLException {
        String sql = "SELECT id FROM courses WHERE id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, courseId);
        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();
        rs.close();
        ps.close();
        return exists;
    }

    // =============================
    // ENROLLMENTS
    // =============================

    public boolean checkEnrollment(int studentId, int courseId) throws SQLException {
        String sql = "SELECT id FROM enrollments WHERE student_id = ? AND course_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, studentId);
        ps.setInt(2, courseId);

        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();

        rs.close();
        ps.close();
        return exists;
    }

    public void insertEnrollment(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO enrollments (student_id, course_id) VALUES (?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, studentId);
        ps.setInt(2, courseId);

        ps.executeUpdate();
        ps.close();
    }

    public int countEnrollments(int studentId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM enrollments WHERE student_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, studentId);
        ResultSet rs = ps.executeQuery();

        rs.next();
        int count = rs.getInt(1);

        rs.close();
        ps.close();
        return count;
    }

    // =============================
    // JOIN
    // =============================
    public ResultSet getStudentCourses(int studentId) throws SQLException {
        String sql =
                "SELECT c.id, c.course_name, c.credits, c.teacher_id " +
                        "FROM enrollments e " +
                        "JOIN courses c ON e.course_id = c.id " +
                        "WHERE e.student_id = ?";

        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, studentId);
        return ps.executeQuery();
    }
}