package com.company.controllers;

import com.company.repositories.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentController {

    private Repository repo = new Repository();
    private String role = "student";

    public void setRole(String role) {
        this.role = role;
    }
    public boolean isAdmin() {
        return role.equals("admin");
    }

    // =============================
    // РЕГИСТРАЦИЯ СТУДЕНТА
    // =============================
    public void registerStudent(String firstName, String lastName, String email) {
        try {
            if (firstName.isBlank() || lastName.isBlank()) {
                System.out.println("❌ Имя и фамилия не могут быть пустыми");
                return;
            }

            if (!email.contains("@")) {
                System.out.println("❌ Некорректный email");
                return;
            }

            if (repo.checkEmailExists(email)) {
                System.out.println("❌ Такой email уже существует");
                return;
            }

            repo.insertStudent(firstName, lastName, email);
            System.out.println("✅ Студент успешно добавлен");

        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // =============================
    // ЗАПИСЬ НА КУРС
    // =============================
    public void enrollStudent(int studentId, int courseId) {
        if (studentId <= 0 || courseId <= 0) {
            System.out.println("❌ Invalid IDs");
            return;
        }
        if (!isAdmin()) {
            System.out.println("⛔ Only admin can enroll students!");
            return;
        }
        try {
            if (!repo.courseExists(courseId)) {
                System.out.println("❌ Курс не найден");
                return;
            }

            if (repo.checkEnrollment(studentId, courseId)) {
                System.out.println("❌ Студент уже записан на этот курс");
                return;
            }

            repo.insertEnrollment(studentId, courseId);
            System.out.println("✅ Студент записан на курс");

        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // =============================
    // СТАТУС СТУДЕНТА
    // =============================
    public String getStudentStatus(int studentId) {
        try {
            int count = repo.countEnrollments(studentId);

            if (count == 0) return "Not enrolled";
            if (count <= 2) return "Light Load";
            if (count <= 4) return "Normal Load";
            return "Heavy Load";

        } catch (SQLException e) {
            return "Unknown (error)";
        }
    }

    // =============================
    // ПОКАЗАТЬ ВСЕХ СТУДЕНТОВ
    // =============================
    public void showAllStudents() {
        try {
            ResultSet rs = repo.getAllStudents();

            System.out.println("\n📋 СПИСОК СТУДЕНТОВ");
            while (rs.next()) {
                System.out.printf(
                        "%d | %s %s | %s\n",
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // =============================
    // ПОКАЗАТЬ ВСЕ КУРСЫ
    // =============================
    public void showAllCourses() {
        try {
            ResultSet rs = repo.getAllCourses();

            System.out.println("\n📚 СПИСОК КУРСОВ");
            while (rs.next()) {
                System.out.printf(
                        "%d | %s | Кредиты: %d | Teacher ID: %d\n",
                        rs.getInt("id"),
                        rs.getString("course_name"),
                        rs.getInt("credits"),
                        rs.getInt("teacher_id")
                );
            }

        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // =============================
    // ПОКАЗАТЬ ВСЕ КУРСЫ СТУДЕНТА
    // =============================
    public void showStudentCourses(int studentId) {
        try {
            ResultSet rs = repo.getStudentCourses(studentId);

            System.out.println("\n📘 Курсы студента:");
            boolean has = false;

            while (rs.next()) {
                has = true;
                System.out.printf(
                        "%d | %s | Кредиты: %d | Teacher ID: %d\n",
                        rs.getInt("id"),
                        rs.getString("course_name"),
                        rs.getInt("credits"),
                        rs.getInt("teacher_id")
                );
            }

            if (!has) {
                System.out.println("❗ Студент не записан ни на один курс");
            }

        } catch (SQLException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}