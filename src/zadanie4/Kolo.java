package zadanie4;

import java.util.Objects;

public class Kolo extends Figura {
    private final double dlugosc;

    public Kolo(double dlugosc) {
        this.dlugosc = dlugosc;
    }

    @Override
    public String toString() {
        if (numerFigury != 0) {
            return String.format("Figura nr %.0f: Kolo o promieniu %.0f.", numerFigury, (dlugosc/2));
        }
        return "Figura nr " + numerFigury + ": Kolo o promieniu " + (dlugosc/2) + ".";
    }

    @Override
    public double obwod() {
        return 2 * Math.PI * (dlugosc / 2);
    }

    @Override
    public double pole() {
        return Math.PI * (dlugosc / 2) * (dlugosc / 2);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Kolo kolo = (Kolo) o;
        return Double.compare(dlugosc, kolo.dlugosc) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dlugosc);
    }
}
