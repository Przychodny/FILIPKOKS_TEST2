package zadanie1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {
    public static List<Mother> loadMothers(String filePath) throws IOException {
        List<Mother> mothers = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Mother mother = createMother(line);
                mothers.add(mother);
            }
        } //todo catch
        return mothers;
    }

    private static Mother createMother(String line) {
        String[] data = line.split(" ");
        int id = Integer.parseInt(data[0]);
        String name = data[1];
        int age = Integer.parseInt(data[2]);

        return new Mother(id, name, age);
    }

    public static List<Child> loadChildren(String filePath, List<Mother> listOfMothers) {
        List<Child> children = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Child child = createChild(line, listOfMothers);
                children.add(child);
            }
        } catch (IOException ex) {
            throw new RuntimeException("Cannot handle file with path: %s".formatted(filePath));
        }
        return children;
    }

    private static Child createChild(String line, List<Mother> listOfMothers) {
        String[] data = line.split(" ");
        int id = Integer.parseInt(data[0]);
        char sex = data[1].charAt(0);
        String name = data[2];
        LocalDate dayOfBirth = LocalDate.parse(data[3]);
        int weight = Integer.parseInt(data[4]);
        int height = Integer.parseInt(data[5]);
        int idOfMother = Integer.parseInt(data[6]);

        Mother mother = findMotherById(listOfMothers, idOfMother);
        return new Child(id, sex, name, dayOfBirth, weight, height, mother);
    }

    private static Mother findMotherById(List<Mother> listOfMothers, int idOfMother) {
        for (Mother mother : listOfMothers) {
            if (mother.getId() == idOfMother) {
                return mother;
            }
        }
        throw new RuntimeException("Didn`t find mother by id: " + idOfMother);
    }
}
