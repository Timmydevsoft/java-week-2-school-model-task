package org.timmy;

import java.util.Scanner;

import org.timmy.school.academics.Course;
import org.timmy.school.people.*;

public class App {

    static Scanner scanner = new Scanner(System.in);

    static Principal principal = new Principal("Mrs Ade", 52, "P001");
    static Teacher teacher;
    static Course course;

    public static void main(String[] args) {

        int option;

        do {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (option) {
                case 1:
                    applyForAdmission();
                    break;
                case 2:
                    checkApplicantStatus();
                    break;
                case 3:
                    admitApplicant();
                    break;
                case 4:
                    createTeacher();
                    break;
                case 5:
                    createCourse();
                    break;
                case 6:
                    enrollStudentInCourse();
                    break;
                case 7:
                    expelStudent();
                    break;
                case 8:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid option");
            }

        } while (option != 8);

        scanner.close();
        System.out.println("Thank you for using School Utility App");
    }

    static void showMenu() {
        System.out.println("\n==== SCHOOL UTILITY APP ====");
        System.out.println("1. Apply for admission");
        System.out.println("2. Check applicant status");
        System.out.println("3. Admit applicant");
        System.out.println("4. Create teacher");
        System.out.println("5. Create course");
        System.out.println("6. Enroll student in course");
        System.out.println("7. Expel student");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }


    static void applyForAdmission() {
        System.out.print("Enter applicant name: ");
        String name = scanner.nextLine();
        System.out.print("Enter applicant age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        Applicant applicant = new Applicant(name, age);
        principal.addApplicant(applicant);

        System.out.println("Application submitted successfully");
    }

    static void checkApplicantStatus() {
        System.out.print("Enter applicant name: ");
        String name = scanner.nextLine();

        principal.checkApplicantStatus(name);
    }

    static void admitApplicant() {
        System.out.print("Enter applicant name to admit: ");
        String name = scanner.nextLine();

        principal.admitApplicant(name);
    }

    static void createTeacher() {
        System.out.print("Enter teacher name: ");
        String name = scanner.nextLine();
        System.out.print("Enter teacher age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter teacher ID: ");
        String id = scanner.nextLine();

        teacher = new Teacher(name, age, id);
        System.out.println("Teacher created successfully");
    }

    static void createCourse() {
        System.out.print("Enter course code: ");
        String code = scanner.nextLine();
        System.out.print("Enter course name: ");
        String name = scanner.nextLine();

        course = new Course(code, name);
        System.out.println("Course created successfully");
    }

    static void enrollStudentInCourse() {
        if (teacher == null || course == null) {
            System.out.println("Ensure teacher and course exist");
            return;
        }

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        Student student = principal.getStudentByName(studentName);

        if (student == null) {
            System.out.println("Student not found");
            return;
        }

        teacher.teachCourse(course);
        student.takeCourse(course);

        System.out.println(student.getName() + " enrolled in " + course.getCourseName());
    }

    static void expelStudent() {
        System.out.print("Enter student name to expel: ");
        String name = scanner.nextLine();

        principal.expelStudent(name);
    }
}
