package org.example;

import java.util.*;

public class Database {
    private static Database database;
    Set<Museum> museums;
    Set<Group> groups;

    public Database() {
        museums = new HashSet<>();
        groups = new HashSet<>();
    }

    public static Database getInstance() {
        if (database == null) {
            database = new Database();
        }
        return database;
    }

    public void addMuseum(Museum museum) {
        museums.add(museum);
    }

    public void addMuseums(Set<Museum> museums) {
        this.museums.addAll(museums);
    }

    public void addGroup(Group group) {
        groups.add(group);
    }

    public void addGroups(Set<Group> groups) {
        this.groups.addAll(groups);
    }

    public static class GroupNotExistsException extends Exception {
        public GroupNotExistsException(Integer museumCode, String timetable) {
            super(museumCode + " ## " + timetable + " ## GroupNotExistsException: Group does not exist. ## ");
        }
    }

    public Group mainGroup(Integer museumCode, String timetable) throws GroupNotExistsException {
        for (Group group : groups) {
            if (group.museumCode.equals(museumCode) && group.timetable.equals(timetable)) {
                return group;
            }
        }
        throw new GroupNotExistsException(museumCode, timetable);
    }

    public Museum findMuseum(Integer museumCode) {
        for (Museum museum : museums) {
            if (museum.code == museumCode) {
                return museum;
            }
        }
        return null;
    }

    public void reset() {
        museums.clear();
        groups.clear();
    }
}
