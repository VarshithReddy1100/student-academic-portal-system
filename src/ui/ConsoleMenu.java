package ui;

import model.Student;
import service.StudentService;

import java.util.Scanner;

public class ConsoleMenu {

    public static void start() {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("        🎓 STUDENT PORTAL");
            System.out.println("=================================");
            System.out.println("1. Login");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Roll Number: ");
                    String roll = sc.nextLine();

                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    Student student = service.login(roll, pass);

                    if (student == null) {
                        System.out.println("❌ Invalid credentials!");
                        break;
                    }

                    System.out.println("✅ Login successful!");
                    showDashboard(sc, service, student);
                }

                case 2 -> {
                    System.out.println("Exiting portal...");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void showDashboard(Scanner sc,
                                      StudentService service,
                                      Student student) {

        while (true) {

            System.out.println("\n===============================");
            System.out.println(" Welcome, " + student.getName());
            System.out.println("===============================");
            System.out.println("1. View Profile");
            System.out.println("2. View Marks");
            System.out.println("3. View Attendance");
            System.out.println("4. View CGPA");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1 -> {
                    System.out.println("\n----- PROFILE -----");
                    System.out.println("Roll No: " + student.getRollNumber());
                    System.out.println("Name   : " + student.getName());
                    System.out.println("Email  : " + student.getEmail());
                    System.out.println("Dept   : " + student.getDepartment());
                    System.out.println("Year   : " + student.getYear());
                }

                case 2 -> service.viewMarks(student.getId());

                case 3 -> service.viewAttendance(student.getId());

                case 4 -> {
                    double cgpa = service.calculateCGPA(student.getId());
                    System.out.printf("CGPA: %.2f%n", cgpa);
                }

                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
