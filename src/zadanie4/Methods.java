package zadanie4;

public class Methods {
    public static Figura getFiguraZNajwiekszymObwodem(Figura[] figury) {
        Figura figuraZNajwiekszymObwodem = null;
        double maxObwod = 0;

        for (Figura figura : figury) {
            if (figura.obwod() > maxObwod) {
                maxObwod = figura.obwod();
                figuraZNajwiekszymObwodem = figura;
            }
        }
        return figuraZNajwiekszymObwodem;
    }

    public static Figura getFiguraZNajwiekszymPolem(Figura[] figury) {
        Figura figuraZNajwiekszymPolem = null;
        double maxPole = 0;

        for (Figura figura : figury) {
            if (figura.obwod() > maxPole) {
                maxPole = figura.pole();
                figuraZNajwiekszymPolem = figura;
            }
        }
        return figuraZNajwiekszymPolem;
    }
}
