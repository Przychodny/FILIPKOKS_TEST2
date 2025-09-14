package zadanie3;

public class Methods {
    public static Person getPersonWithTheBiggestIncome(Person[] people) {
        Person personWithTheBiggestIncome = null;
        double maxNumber = 0;

        for (Person person : people) {
            if (person != null && person.getIncome() > maxNumber) {
                maxNumber = person.getIncome();
                personWithTheBiggestIncome = person;
            }
        }
        return personWithTheBiggestIncome;
    }

    public static int getNumberOfWomen(Person[] people) {
        int iloscKobiet = 0;

        for (Person osoba : people) {
            if (osoba != null && osoba.getSex().equals("Kobieta".toLowerCase())) {
                iloscKobiet++;
            }
        }
        return iloscKobiet;
    }
}
