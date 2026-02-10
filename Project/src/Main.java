package com.company.views;

import com.company.controllers.StudentController;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentController controller = new StudentController();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите роль (admin/student): ");
        String role = scanner.nextLine();
        controller.setRole(role);

        while (true) {
            showMenu();
            int choice = getIntInput(scanner);

            switch (choice) {
                case 1 -> {
                    if (!controller.isAdmin()) {
                        System.out.println("❌ Доступ запрещен. Только для администратора");
                        break;
                    }
                    registerStudent(controller, scanner);
                }
                case 2 -> {
                    if (!controller.isAdmin()) {
                        System.out.println("❌ Доступ запрещен. Только для администратора");
                        break;
                    }
                    enrollInCourse(controller, scanner);
                }
                case 3 -> controller.showAllStudents();
                case 4 -> controller.showAllCourses();
                case 5 -> showStatus(controller, scanner);
                case 6 -> showStudentCourses(controller, scanner);
                case 0 -> {
                    System.out.println("\n👋 До свидания!");
                    return;
                }
                default -> System.out.println("❌ Неверный выбор!");
            }

            pressEnterToContinue(scanner);
        }
    }

    private static void showMenu() {
        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║   UNIVERSITY MANAGEMENT SYSTEM        ║");
        System.out.println("╚═══════════════════════════════════════╝");
        System.out.println("1. 📝 Регистрация студента");
        System.out.println("2. 📚 Запись на курс");
        System.out.println("3. 👥 Показать всех студентов");
        System.out.println("4. 📖 Показать все курсы");
        System.out.println("5. 🎓 Показать статус студента");
        System.out.println("6. 📘 Показать курсы студента (JOIN)");
        System.out.println("0. 🚪 Выход");
        System.out.print("Выберите действие: ");
    }

    private static void registerStudent(StudentController controller, Scanner scanner) {
        System.out.println("\n═══ РЕГИСТРАЦИЯ СТУДЕНТА ═══");
        System.out.print("Имя: ");
        String firstName = scanner.nextLine();
        System.out.print("Фамилия: ");
        String lastName = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        controller.registerStudent(firstName, lastName, email);
    }

    private static void enrollInCourse(StudentController controller, Scanner scanner) {
        System.out.println("\n═══ ЗАПИСЬ НА КУРС ═══");

        controller.showAllStudents();
        controller.showAllCourses();

        System.out.print("\nID студента: ");
        int studentId = getIntInput(scanner);
        System.out.print("ID курса: ");
        int courseId = getIntInput(scanner);

        controller.enrollStudent(studentId, courseId);
    }

    private static void showStatus(StudentController controller, Scanner scanner) {
        System.out.println("\n═══ СТАТУС СТУДЕНТА ═══");
        System.out.print("ID студента: ");
        int studentId = getIntInput(scanner);

        String status = controller.getStudentStatus(studentId);
        System.out.println("Статус: " + status);
    }

    private static void showStudentCourses(StudentController controller, Scanner scanner) {
        System.out.print("ID студента: ");
        int id = getIntInput(scanner);
        controller.showStudentCourses(id);
    }

    private static int getIntInput(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.print("❌ Введите корректное число: ");
            }
        }
    }

    private static void pressEnterToContinue(Scanner scanner) {
        System.out.println("\n[Нажмите Enter для продолжения]");
        scanner.nextLine();
    }
}
