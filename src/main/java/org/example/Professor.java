package org.example;

public class Professor extends Person {
    int experience;
    String school;

    public Professor(String surname, String name, String role, int experience, String school) {
        super(surname, name, role);
        this.experience = experience;
        this.school = school;
    }

    public String toString() {
        return super.toString() + ", school=" + school+ ", experience=" + experience;
    }
}
