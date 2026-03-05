package org.example;

import java.util.*;

public class Group {
    List<Person> members;
    Professor guide;
    Integer museumCode;
    String timetable;

    public Group(Professor guide, Integer museumCode, String timetable) {
        this.members = new ArrayList<>();
        this.guide = guide;
        this.museumCode = museumCode;
        this.timetable = timetable;
    }

    public static class GuideExistsException extends Exception {
        public GuideExistsException(Integer museumCode, String timetable, Person person) {
            super(museumCode + " ## " + timetable + " ## GuideExistsException: Guide already exists. ## " +
                    "(new guide: " + person + ")");
        }
    }

    public void addGuide(Professor person) throws GuideExistsException {
        if (guide != null) {
            throw new GuideExistsException(museumCode, timetable, guide);
        }
        guide = person;
    }

    public static class GuideTypeException extends Exception {
        public GuideTypeException(Integer museumCode, String timetable, Person person) {
            super(museumCode + " ## " + timetable + " ## GuideTypeException: Guide must be a professor. ## " +
                    "(new guide: " + person + ")");
        }
    }

    public void isGuide(Person person) throws GuideTypeException {
        if (person.getClass() != Professor.class) {
            throw new GuideTypeException(museumCode, timetable, person);
        }
    }

    public static class GroupThresholdException extends Exception {
        public GroupThresholdException(Integer museumCode, String timetable, Person member) {
            super(museumCode + " ## " + timetable + " ## GroupThresholdException: Group cannot have " +
                    "more than 10 members. ## (new member: " + member + ")");
        }
    }

    public void addMember(Person person) throws GroupThresholdException {
        if (members.size() < 10) {
            members.add(person);
        } else {
            throw new GroupThresholdException(museumCode, timetable, person);
        }
    }

    public static class PersonNotExistsException extends Exception {
        public PersonNotExistsException(Integer museumCode, String timetable, Person member) {
            super(museumCode + " ## " + timetable + " ## PersonNotExistsException: " +
                    "Person was not found in the group. ## (" + member + ")");
        }
    }

    public void removeMember(Person person) throws PersonNotExistsException {
        if (members.contains(person)) {
            members.remove(person);
        } else {
            throw new PersonNotExistsException(museumCode, timetable, person);
        }
    }

    public void resetGuide() {
        guide = null;
    }

    public boolean findGuide(Person person) {
        return guide.equals(person);
    }
}
