package org.timmy.school.people;

public class Applicant extends Person{
    private boolean admissionStatus;
    Applicant(String name, int age){
        super(name, age);
    }

    public String checkStatus(){
        return admissionStatus? "Congratulations, you have been admitted":
                "Application under review";
    }

     void markAdmitted(boolean status){
        admissionStatus = status;
    }
}
