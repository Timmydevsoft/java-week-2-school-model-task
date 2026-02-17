package org.timmy.school.people;

import org.timmy.school.academics.CanLearn;
import org.timmy.school.academics.Course;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements CanLearn {

    private List<Course> courses = new ArrayList<>();
    private boolean expelled;

    public Student(String name, int age) {
        super(name, age);
    }

    @Override
    public void takeCourse(Course course) {
        courses.add(course);
    }

    public void setExpelled(boolean expelled) {
        this.expelled = expelled;
    }

    public boolean isExpelled() {
        return expelled;
    }
}
