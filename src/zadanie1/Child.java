package zadanie1;

import java.time.LocalDate;

public class Child {
    private int id;
    private char sex;
    private String name;
    private LocalDate dayOfBirth;
    private int weight;
    private int height;
    private Mother mother;

    public Child(int id, char sex, String name, LocalDate dayOfBirth, int weight, int height, Mother mother) {
        this.id = id;
        this.sex = sex;
        this.name = name;
        this.dayOfBirth = dayOfBirth;
        this.weight = weight;
        this.height = height;
        this.mother = mother;
        mother.addChild(this);
    }
    public char getSex() {
        return sex;
    }

    public String getName() {
        return name;
    }

    public LocalDate getDayOfBirth() {
        return dayOfBirth;
    }

    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public Mother getMother() {
        return mother;
    }

    @Override
    public String toString() {
        return "Child{" +
                "id=" + id +
                ", sex=" + sex +
                ", name='" + name + '\'' +
                ", dayOfBirth=" + dayOfBirth +
                ", weight=" + weight +
                ", height=" + height +
                ", mother=" + (mother != null ? mother.getName() : "null") +
                '}';
    }
}
