 package zadanie4;

import java.util.Objects;

abstract class Figura {
    private static int liczbaFigur = 0;
    protected double numerFigury;

    public Figura() {
        this.numerFigury = 0.0;
    }

    protected static int przypiszNumer() {
        return ++liczbaFigur;
    }

    public static Figura stworzKwadrat(int bok) {
        przypiszNumer();
        Kwadrat k = new Kwadrat(bok);
        k.numerFigury = liczbaFigur;
        return k;
    }

    public static Figura stworzKolo(int promien) {
        przypiszNumer();
        Kolo k  = new Kolo(promien);
        k.numerFigury = liczbaFigur;
        return k;
    }

    public static Figura stworzProstokat(int dlugosc, int szerokosc) {
        Prostokat p = new Prostokat(dlugosc, szerokosc);
        przypiszId(p);
        return p;
    }

    private static void przypiszId(Figura f) {
        ++liczbaFigur;
        f.numerFigury = liczbaFigur;
    }

    @Override
    public abstract String toString();

    public abstract double obwod();

    public abstract double pole();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Figura figura = (Figura) o;
        return numerFigury == figura.numerFigury;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numerFigury);
    }
}
