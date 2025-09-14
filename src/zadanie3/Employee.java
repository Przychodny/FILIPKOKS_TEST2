package zadanie3;

public class Employee extends Person {
    private String position;
    private double salary;

    public Employee(String name, String surname, String pesel, String town, String position, double salary) {
        super(name, surname, pesel, town);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public double getIncome() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "position='" + position + '\'' +
                ", salary=" + salary +
                '}';
    }
}
