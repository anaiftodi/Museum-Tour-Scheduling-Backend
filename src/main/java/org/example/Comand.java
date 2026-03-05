package org.example;

import java.io.*;

public abstract class Comand {
    public abstract void execute(String filePath);
}

class museumComands extends Comand {
    public void execute(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath + ".in"));
             BufferedWriter writer = new BufferedWriter(new FileWriter(filePath + ".out"))) {

            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("\\|");
                try {
                    if (tokens[0].equals("ADD MUSEUM")) {
                        Location location = new Location.Builder(tokens[3], Integer.parseInt(tokens[16]))
                                .setLocality(tokens[4])
                                .setAdminUnit(tokens[5])
                                .setAddress(tokens[6])
                                .setLatitude(Integer.parseInt(tokens[18].replace(",", "")))
                                .setLongitude(Integer.parseInt(tokens[19].replace(",", "")))
                                .build();

                        Museum museum = new Museum.Builder(tokens[2], Long.parseLong(tokens[1]), Long.parseLong(tokens[14]), location)
                                .setManager(new Person(tokens[13], tokens[15], "Director"))
                                .setFoundingYear(tokens[10].isEmpty() ? null : Integer.parseInt(tokens[10]))
                                .setPhoneNumber(tokens[7])
                                .setFax(tokens[8])
                                .setEmail(tokens[12])
                                .setUrl(tokens[11])
                                .setProfile(tokens[15])
                                .build();

                        Database.getInstance().addMuseum(museum);
                        writer.write(Long.parseLong(tokens[1]) + ": " + tokens[2] + "\n");
                    }
                } catch (IndexOutOfBoundsException | NullPointerException | NumberFormatException e) {
                    writer.write("Exception: Data is broken. ## (" + line + ")\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Missing in/out files");
        }
    }
}

class groupComands extends Comand {
    public void execute(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath + ".in"));
             BufferedWriter writer = new BufferedWriter(new FileWriter(filePath + ".out"))) {

            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("\\|");

                    Person person = getPerson(tokens);
                    if (tokens[0].equals("ADD GUIDE")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);
                            try {
                                group.isGuide(person);
                                try {
                                    group.addGuide((Professor)person);
                                    writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## new guide: " + person + "\n");

                                    registerGuide(tokens, person);
                                } catch (Group.GuideExistsException e) {
                                    writer.write(e.getMessage() + "\n");
                                }

                            } catch (Group.GuideTypeException e) {
                                writer.write(e.getMessage() + "\n");
                            }

                        } catch (Database.GroupNotExistsException e) {
                            Database.getInstance().addGroup(new Group((Professor)person, Integer.parseInt(tokens[9]), tokens[10]));
                            writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## new guide: " + person + "\n");

                            registerGuide(tokens, person);
                        }
                    }

                    if (tokens[0].equals("REMOVE GUIDE")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);
                            group.resetGuide();

                            if (Database.getInstance().findMuseum(Integer.parseInt(tokens[9])) != null ) {
                                Database.getInstance().findMuseum(Integer.parseInt(tokens[9])).guides.remove(person);
                            }
                            writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## removed guide: " + person + "\n");

                        } catch (Database.GroupNotExistsException e) {
                            Database.getInstance().addGroup(new Group((Professor)person, Integer.parseInt(tokens[9]), tokens[10]));
                            writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## new guide: " + person + "\n");
                        }
                    }

                    if (tokens[0].equals("ADD MEMBER")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);
                            try {
                                group.addMember(person);
                                writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## new member: " + person + "\n");
                            } catch (Group.GroupThresholdException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        } catch (Database.GroupNotExistsException e) {
                            writer.write(e.getMessage () + "(new member: " + person + ")\n");
                        }
                    }

                    if (tokens[0].equals("REMOVE MEMBER")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);
                            try {
                                group.removeMember(person);
                                writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## removed member: " + person + "\n");
                            } catch (Group.PersonNotExistsException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        } catch (Database.GroupNotExistsException e) {
                            writer.write(e.getMessage () + "(removed member: " + person + ")\n");
                        }
                    }

                    if (tokens[0].equals("FIND MEMBER")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);

                            if (group.members.contains(person)) {
                                writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## member found: " + person + "\n");
                            } else {
                                writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## member not exists: " + person + "\n");
                            }
                        } catch (Database.GroupNotExistsException e) {
                            writer.write(e.getMessage() + "(find member: " + person + ")\n");
                        }
                    }

                    if (tokens[0].equals("FIND GUIDE")) {
                        try {
                            Group group = Database.getInstance().mainGroup(Integer.parseInt(tokens[9]), tokens[10]);

                            try {
                                group.isGuide(person);
                                boolean found = group.findGuide(person);
                                if (found) {
                                    writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## guide found: " + person + "\n");
                                } else {
                                    writer.write(Integer.parseInt(tokens[9]) + " ## " + tokens[10] + " ## guide not exists: " + person + "\n");
                                }
                            } catch (Group.GuideTypeException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        } catch (Database.GroupNotExistsException e) {
                            writer.write(e.getMessage() + "(find guide: " + person + ")\n");
                        }
                    }
            }
        } catch (IOException e) {
            System.out.println("Missing in/out files");
        }
    }

    private void registerGuide(String[] tokens, Person person) {
        Museum museum = Database.getInstance().findMuseum(Integer.parseInt(tokens[9]));
        if (museum != null) {
            person.addMuseum(museum);
            museum.addGuide(person);
        }
    }

    private Person getPerson(String[] tokens) {
        Person guide = null;
        if (tokens[3].equals("profesor")) {
            guide = new Professor(tokens[1], tokens[2], tokens[8], Integer.parseInt(tokens[7]), tokens[6]);
            guide.setAge(Integer.parseInt(tokens[4]));
            guide.setEmail(tokens[5]);
        }

        if (tokens[3].equals("student")) {
            guide = new Student(tokens[1], tokens[2], tokens[8], tokens[6], Integer.parseInt(tokens[7]));
            guide.setAge(Integer.parseInt(tokens[4]));
            guide.setEmail(tokens[5]);
        }
        return guide;
    }
}

class eventComands extends Comand {
    public void execute(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath + ".in"));
             BufferedWriter writer = new BufferedWriter(new FileWriter(filePath + ".out"))) {

            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("\\|");
                if (tokens[0].equals("ADD EVENT")) {
                    writer.write(Database.getInstance().findMuseum(Integer.parseInt(tokens[1])).setEvent(tokens[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("Missing in/out files");
        }
    }
}