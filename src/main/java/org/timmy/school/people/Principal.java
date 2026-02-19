package org.timmy.school.people;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Principal extends Staff {

    private List<Applicant> applicants = new ArrayList<>();
    private List<Student> students = new ArrayList<>();

    public Principal(String name, int age, String staffId) {
        super(name, age, staffId);
    }

    // Applicant applies
    public void addApplicant(Applicant applicant) {
        applicants.add(applicant);
    }

    // Admit applicant by name
    public void admitApplicant(String applicantName) {
        for (Applicant applicant : applicants) {

            if (applicant.getName().equalsIgnoreCase(applicantName)) {

                if (applicant.getAge() >= 10) {
                    applicant.setAdmissionStatus("Admitted");
                    students.add(new Student(applicant.getName(), applicant.getAge()));
                    System.out.println(applicantName + " has been admitted");
                } else {
                    applicant.setAdmissionStatus("Rejected: Under age");
                    System.out.println(applicantName + " was rejected (under age)");
                }

                return;
            }
        }
        System.out.println("Applicant not found");
    }

    // Check applicant status by name
    public void checkApplicantStatus(String name) {
        for (Applicant applicant : applicants) {
            if (applicant.getName().equalsIgnoreCase(name)) {
                System.out.println(applicant.checkStatus());
                return;
            }
        }
        System.out.println("Applicant not found");
    }

    // Get student by name
    public Student getStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    // 🔥 EXPULSION LOGIC (what was missing)
    public void expelStudent(String studentName) {
        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getName().equalsIgnoreCase(studentName)) {
                student.setExpelled(true);
                iterator.remove(); // remove from active students
                System.out.println(studentName + " has been expelled");
                return;
            }
        }

        System.out.println("Student not found");
    }

    @Override
    public void performDuties() {
        System.out.println("Managing admissions, students, and discipline");
    }
}
