import Zaposleni.*;
import Prostorija.*;
import IspitniRok.*;

import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {
        LocalDate datumZaposlenja1 = LocalDate.of(2026, 12, 31);
        Profesor profesor = new Profesor("ProfesorIme", "ProfesorPrezime", 9, 17, "dr", datumZaposlenja1);
        Asistent asistent1 = new Asistent("AsistentIme1", "AsistentPrezime2", 9, 17, datumZaposlenja1);
        Asistent asistent2 = new Asistent("AsistentIme2", "AsistentPrezime2", 9, 17, datumZaposlenja1);

        Sala sala1 = new Sala("S2", "slusaonica", 30);
        Sala sala2 = new Sala("IK", "slusaonica", 30);

        Rezervacija rezervacija1 = new Rezervacija(sala1, asistent1, "Objektno orijentisano programiranje", "utorak 10-15 h");
        Rezervacija rezervacija2 = new Rezervacija(sala2, profesor, "Objektno orijentisano programiranje", "sreda 10-15 h");
        Rezervacija rezervacija3 = new Rezervacija(sala1, asistent2, "Objektno orijentisano programiranje", "cetvrtak 10-15 h");

        IspitniRok ispitniRok = new IspitniRok();
        ispitniRok.dodajRezervaciju(rezervacija1);
        ispitniRok.dodajRezervaciju(rezervacija2);
        ispitniRok.dodajRezervaciju(rezervacija3);

        ispitniRok.prikaziSve();
    }
}