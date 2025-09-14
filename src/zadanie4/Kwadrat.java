package zadanie4;

import java.util.Objects;

public class Kwadrat extends Figura {
    private int bok;
    public Kwadrat (int bok) {
        super(0.0);
        this.bok = bok;
    }

    public Kwadrat(int numer, int bok) {
        super(numer);
        this.bok = bok;
    }

    @Override
    public String toString() {
        if (numerFigury != 0) {
            return String.format("Figura nr %.0f: Kwadrat o boku %d.", numerFigury, bok);
        }
        return "Figura nr " + numerFigury + ": Kwadrat o boku " + bok + ".";
    }
    @Override
    public double obwod() {
        return 4 * bok;
    }
    @Override
    public double pole() {
        return bok * bok;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Kwadrat kwadrat = (Kwadrat) o;
        return bok == kwadrat.bok;
    }

    @Override
    public int hashCode() {
        return Objects.hash(bok);
    }
}
