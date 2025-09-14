package zadanie4;

import java.util.ArrayList;
import java.util.List;

import static zadanie4.Methods.getFiguraZNajwiekszymObwodem;
import static zadanie4.Methods.getFiguraZNajwiekszymPolem;

public class Main {
    public static void main(String[] args) {

        Figura[] figury = {Figura.stworzKwadrat(10), Figura.stworzKolo(20), Figura.stworzProstokat(10,20)};
        for(Figura f : figury) {
            System.out.println(f);
        }

        Figura figuraZNajwiekszymObwodem = getFiguraZNajwiekszymObwodem(figury);
        System.out.println(figuraZNajwiekszymObwodem);

        Figura figuraZNajwiekszymPolem = getFiguraZNajwiekszymPolem(figury);
        System.out.println(figuraZNajwiekszymPolem);

        List<Figura> figuryPunktA = new ArrayList<>();
        figuryPunktA.add(Figura.stworzKwadrat(10));
        figuryPunktA.add(Figura.stworzKolo(20));
        figuryPunktA.add(Figura.stworzProstokat(10, 20));

        System.out.println(figuryPunktA.contains(new Kwadrat(10)));

        System.out.println();

        System.out.println("test");
        Figura k = new Kwadrat(30);
        System.out.println(k);
    }
}
