package zadanie3;

import static zadanie3.Methods.getNumberOfWomen;
import static zadanie3.Methods.getPersonWithTheBiggestIncome;

public class Main {
    public static void main(String[] args) {

        Person[] people = new Person[6];

        people[0] = new Student("Beata", "Szydło", "95012201458", "Warszawa", "Informatyka", 1100.0);
        people[1] = new Student("Endriu", "Duda", "96030402563", "Kraków", "Biologia", 1200.0);
        people[2] = new Student("Jarek", "Kaczafi", "96030402563", "Kraków", "Polityczna", 1200.0);

        people[3] = new Employee("Katarzyna", "Wiśniewska", "88051503678", "Poznań", "Programista", 5000.0);
        people[4] = new Employee("Piotr", "Zając", "87062304785", "Gdańsk", "Analityk", 4500.0);
        people[5] = new Employee("Mati", "Morawiecki", "87060423775", "Warszawa", "Polityk", 4500.0);

        Person personWithTheBiggestIncome = getPersonWithTheBiggestIncome(people);
        System.out.println(personWithTheBiggestIncome.getName());

        int numberOfWomen = getNumberOfWomen(people);
        System.out.println(numberOfWomen);
    }
}
