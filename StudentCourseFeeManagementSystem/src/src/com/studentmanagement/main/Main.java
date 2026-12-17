package src.com.studentmanagement.main;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import src. com.studentmanagement.dao.FeeDAO;
import  src.com.studentmanagement.dao.StudentDAO;
import src.com.studentmanagement.model.Fee;
import src.com.studentmanagement.model.Student;

/**
 * This is the class with the main() method - the ENTRY POINT of the program.
 * It only does two things:
 *   1. Shows a text menu and reads what the user typed (using Scanner)
 *   2. Calls the correct DAO method based on the user's choice
 *
 * It never writes SQL itself - all database work is delegated to StudentDAO / FeeDAO.
 */
public class Main {

    // Created once and reused everywhere in this class
    private static Scanner scanner = new Scanner(System.in);
    private static StudentDAO studentDAO = new StudentDAO();
    private static FeeDAO feeDAO = new FeeDAO();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    addFeePayment();
                    break;
                case 7:
                    viewAllFees();
                    break;
                case 8:
                    searchFeeDetails();
                    break;
                case 9:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.");
            }
        }

        scanner.close();
    }

    // ---------- Menu ----------
    private static void printMenu() {
        System.out.println("\n===== STUDENT COURSE & FEE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Add Fee Payment");
        System.out.println("7. View Fee Details");
        System.out.println("8. Search Fee Details");
        System.out.println("9. Exit");
    }

    // ---------- Option 1 ----------
    private static void addStudent() {
        System.out.println("\n-- Add Student --");
        String name = readString("Enter name: ");
        String phone = readString("Enter phone: ");
        String email = readString("Enter email: ");
        String course = readString("Enter course: ");
        Date joiningDate = readDate("Enter joining date (yyyy-MM-dd): ");

        Student student = new Student(name, phone, email, course, joiningDate);
        boolean success = studentDAO.addStudent(student);

        if (success) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    // ---------- Option 2 ----------
    private static void viewAllStudents() {
        System.out.println("\n-- All Students --");
        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ---------- Option 3 ----------
    private static void searchStudent() {
        System.out.println("\n-- Search Student --");
        int id = readInt("Enter student ID: ");

        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id);
        } else {
            System.out.println(student);
        }
    }

    // ---------- Option 4 ----------
    private static void updateStudent() {
        System.out.println("\n-- Update Student --");
        int id = readInt("Enter student ID to update: ");

        Student existing = studentDAO.getStudentById(id);
        if (existing == null) {
            System.out.println("No student found with ID " + id);
            return;
        }

        System.out.println("Current details:\n" + existing);
        System.out.println("Enter new details below:");

        String name = readString("Enter name: ");
        String phone = readString("Enter phone: ");
        String email = readString("Enter email: ");
        String course = readString("Enter course: ");
        Date joiningDate = readDate("Enter joining date (yyyy-MM-dd): ");

        Student updated = new Student(id, name, phone, email, course, joiningDate);
        boolean success = studentDAO.updateStudent(updated);

        if (success) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    // ---------- Option 5 ----------
    private static void deleteStudent() {
        System.out.println("\n-- Delete Student --");
        int id = readInt("Enter student ID to delete: ");

        boolean success = studentDAO.deleteStudent(id);
        if (success) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student. Check that the ID exists.");
        }
    }

    // ---------- Option 6 ----------
    private static void addFeePayment() {
        System.out.println("\n-- Add Fee Payment --");
        int studentId = readInt("Enter student ID: ");

        Student student = studentDAO.getStudentById(studentId);
        if (student == null) {
            System.out.println("No student found with ID " + studentId + ". Add the student first.");
            return;
        }

        double totalFee = readDouble("Enter total fee: ");
        double paidFee = readDouble("Enter paid fee: ");
        double pendingFee = totalFee - paidFee;

        Fee fee = new Fee(studentId, totalFee, paidFee, pendingFee);
        boolean success = feeDAO.addFee(fee);

        if (success) {
            System.out.println("Fee payment recorded! Pending fee = " + pendingFee);
        } else {
            System.out.println("Failed to record fee payment.");
        }
    }

    // ---------- Option 7 ----------
    private static void viewAllFees() {
        System.out.println("\n-- All Fee Details --");
        List<Fee> fees = feeDAO.getAllFees();

        if (fees.isEmpty()) {
            System.out.println("No fee records found.");
            return;
        }
        for (Fee f : fees) {
            System.out.println(f);
        }
    }

    // ---------- Option 8 ----------
    private static void searchFeeDetails() {
        System.out.println("\n-- Search Fee Details --");
        int studentId = readInt("Enter student ID: ");

        List<Fee> fees = feeDAO.getFeesByStudentId(studentId);
        if (fees.isEmpty()) {
            System.out.println("No fee records found for student ID " + studentId);
            return;
        }
        for (Fee f : fees) {
            System.out.println(f);
        }
    }

    // ---------- Small input helpers (keep the menu code above clean) ----------

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume the leftover newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume the leftover newline
        return value;
    }

    private static Date readDate(String prompt) {
        while (true) {
            String input = readString(prompt);
            try {
                return Date.valueOf(input.trim()); // expects format yyyy-MM-dd
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd, e.g. 2026-09-18");
            }
        }
    }
}
