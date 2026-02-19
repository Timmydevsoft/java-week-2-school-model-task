package org.timmy.school.people;

public class Applicant extends Person{
    private String admissionStatus ;
    public Applicant(String name, int age){
        super(name, age);
    }

    public String checkStatus(){
        return this.admissionStatus;
    }

    public void setAdmissionStatus(String admissionStatus) {
        this.admissionStatus = admissionStatus;
    }

}
