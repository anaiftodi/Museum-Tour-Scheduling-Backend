package org.example;

import java.util.HashSet;
import java.util.Set;

public class Museum {
    String name;
    long code;
    long supervisorCode;
    Location location;

    // câmpuri opționale
    Person manager;
    Integer foundingYear;
    String phoneNumber;
    String fax;
    String email;
    String url;
    String profile;

    private String event;
    public Set<Person> guides = new HashSet<>();

    public String Event() {
        return event;
    }
    public String setEvent(String event) {
        this.event = event;

        StringBuilder sb = new StringBuilder();

        for (Person person : guides) {
            sb.append(person.notifyGuide());
        }
        return sb.toString();
    }
    public void addGuide(Person guide) {
        this.guides.add(guide);
    }

    public static class Builder {
        private String name;
        private long code;
        private long supervisorCode;
        private Location location;

        private Person manager;
        private Integer foundingYear;
        private String phoneNumber = "";
        private String fax = "";
        private String email = "";
        private String url = "";
        private String profile = "";

        public Builder(String name, long code, long supervisorCode, Location location) {
            this.name = name;
            this.code = code;
            this.supervisorCode = supervisorCode;
            this.location = location;
        }

        public Builder setManager(Person manager) {
            this.manager = manager;
            return this;
        }

        public Builder setFoundingYear(Integer foundingYear) {
            this.foundingYear = foundingYear;
            return this;
        }

        public Builder setPhoneNumber(String phoneNumber) {
            this.phoneNumber = phoneNumber;
            return this;
        }

        public Builder setFax(String fax) {
            this.fax = fax;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setUrl(String url) {
            this.url = url;
            return this;
        }

        public Builder setProfile(String profile) {
            this.profile = profile;
            return this;
        }

        public Museum build() {
            return new Museum(this);
        }
    }

    private Museum(Builder builder) {
        this.name = builder.name;
        this.code = builder.code;
        this.supervisorCode = builder.supervisorCode;
        this.location = builder.location;
        this.manager = builder.manager;
        this.foundingYear = builder.foundingYear;
        this.phoneNumber = builder.phoneNumber;
        this.fax = builder.fax;
        this.email = builder.email;
        this.url = builder.url;
        this.profile = builder.profile;
    }
}