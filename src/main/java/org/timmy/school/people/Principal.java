package org.timmy.school.people;

public class Principal extends Staff{

    Principal(String name, int age, String staffId){
        super(name, age, staffId);
    }

    @Override
    public void performDuties(){
        System.out.println("Overseeing school administration");
    }

    public void admitApplicant(Applicant applicant) {
        if (applicant.getAge() >= 10) {
            applicant.markAdmitted(true);
        }
    }


    public void expelStudent(Student student) {
        student.setExpelled(true);
        System.out.println(student.getName() + " has been expelled");
    }
}
