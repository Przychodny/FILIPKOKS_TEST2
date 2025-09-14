package zadanie3;

public class Student extends Person {
    private String group;
    private double scholarship;

    public Student(String name, String surname, String pesel, String town, String group, double scholarship) {
        super(name, surname, pesel, town);
        this.group = group;
        this.scholarship = scholarship;
    }

    @Override
    public double getIncome() {
        return scholarship;
    }

    @Override
    public String toString() {
        return "Student{" +
                "group='" + group + '\'' +
                ", scholarship=" + scholarship +
                '}';
    }
}
