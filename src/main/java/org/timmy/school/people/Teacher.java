package org.timmy.school.people;

import org.timmy.school.academics.CanTeach;
import org.timmy.school.academics.Course;

public class Teacher extends Staff implements CanTeach {

    public Teacher(String name, int age, String staffId) {
        super(name, age, staffId);
    }

    @Override
    public void teachCourse(Course course) {
        System.out.println(getName() + " is teaching " + course.getCourseName());
    }

    @Override
    public void performDuties() {
        System.out.println("Teaching students");
    }
}
