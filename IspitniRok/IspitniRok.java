package IspitniRok;
import Prostorija.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class IspitniRok {
    private ArrayList<Rezervacija> rezervacije;

    public IspitniRok() {
        this.rezervacije = new ArrayList<>();
    }

    public void dodajRezervaciju(Rezervacija rezervacija) {
        rezervacije.add(rezervacija);
    }

    public void sortiraj() {
        rezervacije.sort(Comparator.comparing(Rezervacija::toString));
    }

    public void prikaziSve() {
        for (Rezervacija rez : rezervacije) {
            System.out.println(rez.toString());
            System.out.println("-----------------------------");
        }
    }
}