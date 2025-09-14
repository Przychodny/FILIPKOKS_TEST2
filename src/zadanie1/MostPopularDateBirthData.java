package zadanie1;

import java.time.DayOfWeek;

public class MostPopularDateBirthData {
    private DayOfWeek mostPopularDayOfWeek;
    private int numbersOfBirths;

    public MostPopularDateBirthData(DayOfWeek mostPopularDayOfWeek, int numbersOfBirths) {
        this.mostPopularDayOfWeek = mostPopularDayOfWeek;
        this.numbersOfBirths = numbersOfBirths;
    }

    public DayOfWeek getMostPopularDayOfWeek() {
        return mostPopularDayOfWeek;
    }

    public int getNumbersOfBirths() {
        return numbersOfBirths;
    }
}
