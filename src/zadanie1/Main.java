package zadanie1;


import java.util.List;

import static zadanie1.DataLoader.loadChildren;
import static zadanie1.DataLoader.loadMothers;
import static zadanie1.Methods.getDaughterWithMothersName;
import static zadanie1.Methods.getMostPopularDateItd;
import static zadanie1.Methods.getMostPopularDayOfWeek;
import static zadanie1.Methods.getMothersWithMinWeightOfChild;
import static zadanie1.Methods.getMothersWithSiblings;
import static zadanie1.Methods.getNumberOfBirthsInMostPopularDay;
import static zadanie1.Methods.getTheTallestBoy;
import static zadanie1.Methods.getTheTallestGirl;

public class Main {
    public static void main(String[] args) throws Exception {
        String pathOfChildren = "C:\\Users\\Filip\\IdeaProjects\\Test2\\noworodki.txt";
        String pathOfMothers = "C:\\Users\\Filip\\IdeaProjects\\Test2\\mamy.txt";

        List<Mother> listOfMothers = loadMothers(pathOfMothers);
        List<Child> listOfChildren = loadChildren(pathOfChildren, listOfMothers);

        //a) Podaj imię i wzrost najwyższego chłopca oraz imię i wzrost najwyższej dziewczynki.
        System.out.println("The tallest boy: ");
        Child theTallestBoy = getTheTallestBoy(listOfChildren);
        System.out.println(theTallestBoy.getName() + " " + theTallestBoy.getHeight());

        System.out.println("The tallest girl: ");
        Child theTallestGirl = getTheTallestGirl(listOfChildren);
        System.out.println(theTallestGirl.getName() + " " + theTallestGirl.getHeight());

        System.out.println();

        //b) W którym dniu tygodnia urodziło się najwięcej dzieci? Podaj dzien tygodnia i liczbe dzieci.
        System.out.println("The most popular day");
        var mostPopularDayOfWeek = getMostPopularDayOfWeek(listOfChildren);
        var numberOfBirthsInMostPopularDay = getNumberOfBirthsInMostPopularDay(listOfChildren);
        System.out.println(mostPopularDayOfWeek + " " + numberOfBirthsInMostPopularDay);
        var data = getMostPopularDateItd(listOfChildren);
        System.out.println(data.getMostPopularDayOfWeek() + " " + data.getNumbersOfBirths());

        System.out.println();

        //c) Podaj imiona kobiet w wieku poniżej 25 lat, które urodziły dzieci o wadze powyżej 4000 g.
        System.out.println("Mothers under 25 years with children over 4000g: ");
        var mothersWithMinWeightOfChild = getMothersWithMinWeightOfChild(listOfMothers, 4000);
        for (Mother mother : mothersWithMinWeightOfChild) {
            System.out.println(mother.getName());
        }

        System.out.println();

        //d) Podaj imiona i daty urodzenia dziewczynek, które odziedziczyły imię po matce.
        System.out.println("Girls` names and dates of birth with mother`s name: ");
        var daughterWithMothersName = getDaughterWithMothersName(listOfChildren);
        for (Child child : daughterWithMothersName) {
            System.out.println(child.getName() + " " + child.getDayOfBirth());
        }

        System.out.println();

        //e) Znajdz matki które urodziły bliźnięta.
        System.out.println("Mother with siblings");
        var mothersWithSiblings = getMothersWithSiblings(listOfChildren);
        for (Mother mother : mothersWithSiblings) {
            System.out.println(mother);
        }
    }
}





















