package zadanie1;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Methods {

    private static Child getTheTallestChild(List<Child> listOfChildren, char sex) {      //metody prywatne na dole pliku                                            //todo mapa<char, <List>
        if (listOfChildren == null || listOfChildren.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Child tallest = null;
        int maxTall = 0;

        for (Child child : listOfChildren) {
            if (child.getSex() == sex && child.getHeight() > maxTall) {
                maxTall = child.getHeight();
                tallest = child;
            }
        }
        return tallest;
    }

    public static Child getTheTallestBoy(List<Child> listOfChildren) {                                                  //todo mapa<char, <List>
        return getTheTallestChild(listOfChildren, 's');
    }

    public static Child getTheTallestGirl(List<Child> listOfChildren) {
        return getTheTallestChild(listOfChildren, 'c');
    }

    public static MostPopularDateBirthData getMostPopularDateItd(List<Child> listOfChildren) {
        var map = mapOfBirthsInDayOfWeek(listOfChildren);

        var mostPopularDay = mostPopularDayOfWeek(map);
        var number = numberOfBirthsInMostPopularDay(map);

        return new MostPopularDateBirthData(mostPopularDay, number);
    }

    private static Map<DayOfWeek, Integer> mapOfBirthsInDayOfWeek(List<Child> listOfChildren) {
        if (listOfChildren == null || listOfChildren.isEmpty()) { //mozna z tego zrobic metode validate i uzywac wielokrotnie, bo czesto uzywasz
            throw new IllegalArgumentException();
        }
        Map<DayOfWeek, Integer> counterOfDays = new HashMap<>();

        for (Child child : listOfChildren) {
            LocalDate dayOfBirth = child.getDayOfBirth();
            DayOfWeek dayOfWeek = dayOfBirth.getDayOfWeek();

            counterOfDays.put(dayOfWeek, counterOfDays.getOrDefault(dayOfWeek, 0) + 1);
        }
        return counterOfDays;
    }

    private static DayOfWeek mostPopularDayOfWeek(Map<DayOfWeek, Integer> counterOfDays) {
        DayOfWeek theMostPopularDay = null;
        int maxNumberOfBirth = 0;

        for (Map.Entry<DayOfWeek, Integer> entry : counterOfDays.entrySet()) {
            if (entry.getValue() > maxNumberOfBirth) {
                maxNumberOfBirth = entry.getValue();
                theMostPopularDay = entry.getKey();
            }
        }
        return theMostPopularDay;
    }

    private static int numberOfBirthsInMostPopularDay(Map<DayOfWeek, Integer> counterOfDay) {
        int maxNumberOfDay = 0;

        for (Map.Entry<DayOfWeek, Integer> entry : counterOfDay.entrySet()) {
            if (entry.getValue() > maxNumberOfDay) {
                maxNumberOfDay = entry.getValue();
            }
        }
        return maxNumberOfDay;
    }

    public static DayOfWeek getMostPopularDayOfWeek(List<Child> listOfChildren) {
        Map<DayOfWeek, Integer> counterOfBirths = mapOfBirthsInDayOfWeek(listOfChildren);

        return mostPopularDayOfWeek(counterOfBirths);
    }

    public static int getNumberOfBirthsInMostPopularDay(List<Child> listOfChildren) {
        if (listOfChildren == null || listOfChildren.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Map<DayOfWeek, Integer> counterOfBirths = mapOfBirthsInDayOfWeek(listOfChildren);

        return numberOfBirthsInMostPopularDay(counterOfBirths);
    }

    public static List<Mother> getMotherOfMaxAge(List<Mother> listOfMothers, int maxAge) {
        if (listOfMothers == null || listOfMothers.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Mother> mothers = new ArrayList<>();

        for (Mother mother : listOfMothers) {
            if (mother.getAge() < maxAge) {
                mothers.add(mother);
            }
        }
        return mothers;
    }

    public static List<Mother> getMothersWithMinWeightOfChild(List<Mother> listOfMothers, int minWeightOfChild) {
        if (listOfMothers == null || listOfMothers.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Mother> mothersUnder25 = getMotherOfMaxAge(listOfMothers, 25);
        List<Mother> mothers = new ArrayList<>();

        for (Mother mother : mothersUnder25) {
            for (Child child : mother.getListOfChildren()) { //to moglaby byc metoda w matce
                if (child.getWeight() > minWeightOfChild) {
                    mothers.add(mother);
                }
            }
        }
        return mothers;
    }

    public static List<Mother> getMothersWithSiblings(List<Child> listOfChildren) {
        if (listOfChildren == null || listOfChildren.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Mother> mothersWithSiblings = new ArrayList<>();

        for (int i = 0; i < listOfChildren.size(); i++) { //zwraca czy matka ma blizniakow - w matce metoda
            for (int j = i + 1; j < listOfChildren.size(); j++) {
                Child child1 = listOfChildren.get(i);
                Child child2 = listOfChildren.get(j);

                if (child1.getMother().getId() == child2.getMother().getId() && //moglaby byc metoda w child sprawdza czy jest ta sama matka i ten sam dzien urodzenia
                        child1.getDayOfBirth().equals(child2.getDayOfBirth())) {
                    mothersWithSiblings.add(child1.getMother());
                }
            }
        }
        return mothersWithSiblings;
    }

    public static List<Child> getDaughterWithMothersName(List<Child> listOfChildren) {                                  //todo wyciagnij matki z dwojka dzieci
        if (listOfChildren == null || listOfChildren.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Child> daughterWithMotherName = new ArrayList<>();

        for (Child child : listOfChildren) {
            if (child.getSex() == 'c' && child.getName().equals(child.getMother().getName())) { //to tez moznaby wrzucic do matki
                daughterWithMotherName.add(child);
            }
        }
        return daughterWithMotherName;
    }
}
