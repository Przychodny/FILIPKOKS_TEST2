package zadanie4;

import java.util.Objects;

public class Prostokat extends Figura {
    private int dlugosc;
    private int szerokosc;

    public Prostokat(int dlugosc, int szerokosc) {
        super(0);
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
    }

    @Override
    public String toString() {
        if (numerFigury != 0) {
            return String.format("Figura nr %.0f: Prostokat o bokach %dx%d.", numerFigury, dlugosc, szerokosc);
        }
        return "Figura nr " + numerFigury + ": Prostokat o bokach " + dlugosc + "x" + szerokosc + ".";
    }
    @Override
    public double obwod() {
        return 2 * (szerokosc + dlugosc);
    }
    @Override
    public double pole() {
        return dlugosc * szerokosc;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Prostokat prostokat = (Prostokat) o;
        return dlugosc == prostokat.dlugosc && szerokosc == prostokat.szerokosc;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dlugosc, szerokosc);
    }
}
