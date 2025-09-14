package zadanie3;

public class Person {
    private String name;
    private String surname;
    private String pesel;
    private String town;

    public Person(String name, String surname, String pesel, String town) {
        this.name = name;
        this.surname = surname;
        this.pesel = pesel;
        this.town = town;
    }

    public String getName() {
        return name;
    }

    public String getSex() {
        int sexNumber = Integer.parseInt(pesel.substring(10));
        return (sexNumber % 2 == 0) ? "Woman" : "Man";
    }

    public double getIncome() {
        return 0;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", pesel='" + pesel + '\'' +
                ", town='" + town + '\'' +
                '}';
    }
}
