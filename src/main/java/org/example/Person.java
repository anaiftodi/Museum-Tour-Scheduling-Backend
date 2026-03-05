package org.example;

import java.util.Objects;

public class Person {
    String surname;
    String name;
    String role;
    private int age;
    private String email = null;

    Museum museum;

    public Person(String surname, String name, String role) {
        this.surname = surname;
        this.name = name;
        this.role = role;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name) && Objects.equals(surname, person.surname)
                && Objects.equals(role, person.role);
    }

    public void addMuseum(Museum museum) {
        this.museum = museum;
        this.museum.addGuide(this);
    }
    public String notifyGuide() {
        return "To: " + email + " ## Message: " + museum.name + " (" + museum.code + ") " + museum.Event() + "\n";
    }

    public String toString() {
        return "surname=" + surname + ", name=" + name + ", role=" + role +
                ", age=" + age + ", email=" + (email.isEmpty() ? "null" : email);
    }
}
