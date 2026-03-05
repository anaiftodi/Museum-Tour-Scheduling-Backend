package org.example;

public class Main {
    public static void main(String[] args) {
        Database.getInstance().reset();

        if (args.length == 2) {
            String pathType = args[0];
            String filePath = args[1];

            switch (pathType) {
                case "museums":
                    museumComands mc = new museumComands();
                    mc.execute(filePath);
                    break;
                case "groups":
                    groupComands gc = new groupComands();
                    gc.execute(filePath);
                    break;
            }
        }

        if (args.length == 4) {
            String pathType = args[0];
            String museumsFilePath = args[1];
            String groupsFilePath = args[2];
            String eventsFilePath = args[3];

            museumComands mc = new museumComands();
            mc.execute(museumsFilePath);

            groupComands gc = new groupComands();
            gc.execute(groupsFilePath);

            eventComands ec = new eventComands();
            ec.execute(eventsFilePath);
        }
    }
}
