package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.*;
import com.airtribe.learntrack.service.*;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    public static void main(String[] args) {
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();
        EnrollmentRepository enrollmentRepo = new EnrollmentRepository();

        studentService = new StudentService(studentRepo);
        courseService = new CourseService(courseRepo);
        enrollmentService = new EnrollmentService(enrollmentRepo, studentRepo, courseRepo);

        System.out.println("Welcome to LearnTrack!");

        boolean running = true;
        while (running) {
            System.out.print(MenuOptions.MAIN_MENU);
            int choice = readInt();

            switch (choice) {
                case 1:
                    handleStudentMenu();
                    break;
                case 2:
                    handleCourseMenu();
                    break;
                case 3:
                    handleEnrollmentMenu();
                    break;
                case 4:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // ──── Student Menu ────

    private static void handleStudentMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.print(MenuOptions.STUDENT_MENU);
            int choice = readInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewAllStudents(); break;
                case 3: searchStudentById(); break;
                case 4: deactivateStudent(); break;
                case 5: inMenu = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addStudent() {
        try {
            System.out.print("First name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last name: ");
            String lastName = scanner.nextLine();
            System.out.print("Email (or press Enter to skip): ");
            String email = scanner.nextLine();
            System.out.print("Batch: ");
            String batch = scanner.nextLine();

            Student student;
            if (email.trim().isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }
            System.out.println("Student added: " + student);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        List<Student> students = studentService.viewAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private static void searchStudentById() {
        try {
            System.out.print("Enter Student ID: ");
            int id = readInt();
            Student student = studentService.searchStudentById(id);
            System.out.println("Found: " + student);
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        try {
            System.out.print("Enter Student ID to deactivate: ");
            int id = readInt();
            studentService.deactivateStudent(id);
            System.out.println("Student deactivated successfully.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ──── Course Menu ────

    private static void handleCourseMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.print(MenuOptions.COURSE_MENU);
            int choice = readInt();

            switch (choice) {
                case 1: addCourse(); break;
                case 2: viewAllCourses(); break;
                case 3: activateCourse(); break;
                case 4: deactivateCourse(); break;
                case 5: inMenu = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addCourse() {
        try {
            System.out.print("Course name: ");
            String name = scanner.nextLine();
            System.out.print("Description: ");
            String desc = scanner.nextLine();
            System.out.print("Duration in weeks: ");
            int weeks = readInt();

            Course course = courseService.addCourse(name, desc, weeks);
            System.out.println("Course added: " + course);
        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        List<Course> courses = courseService.viewAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            System.out.println("\n--- All Courses ---");
            for (Course c : courses) {
                System.out.println(c);
            }
        }
    }

    private static void activateCourse() {
        try {
            System.out.print("Enter Course ID to activate: ");
            int id = readInt();
            courseService.activateCourse(id);
            System.out.println("Course activated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateCourse() {
        try {
            System.out.print("Enter Course ID to deactivate: ");
            int id = readInt();
            courseService.deactivateCourse(id);
            System.out.println("Course deactivated.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ──── Enrollment Menu ────

    private static void handleEnrollmentMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.print(MenuOptions.ENROLLMENT_MENU);
            int choice = readInt();

            switch (choice) {
                case 1: enrollStudent(); break;
                case 2: viewEnrollmentsByStudent(); break;
                case 3: markCompleted(); break;
                case 4: cancelEnrollment(); break;
                case 5: inMenu = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void enrollStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = readInt();
            System.out.print("Enter Course ID: ");
            int courseId = readInt();

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Enrolled: " + enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = readInt();

            List<Enrollment> enrollments = enrollmentService.viewEnrollmentsByStudent(studentId);
            if (enrollments.isEmpty()) {
                System.out.println("This student has no enrollments yet.");
            } else {
                System.out.println("\n--- Enrollments ---");
                for (Enrollment e : enrollments) {
                    System.out.println(e);
                }
            }
        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void markCompleted() {
        try {
            System.out.print("Enter Enrollment ID: ");
            int id = readInt();
            enrollmentService.markAsCompleted(id);
            System.out.println("Enrollment marked as completed.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void cancelEnrollment() {
        try {
            System.out.print("Enter Enrollment ID: ");
            int id = readInt();
            enrollmentService.cancelEnrollment(id);
            System.out.println("Enrollment cancelled.");
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ──── Input Helper ────

    private static int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine();
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}