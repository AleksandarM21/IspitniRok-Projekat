package Zaposleni;

import java.time.LocalDate;

public class Asistent extends Nastavnik {
    private LocalDate datumZaposlenja;

    public Asistent(String ime, String prezime, int radnoVremeOd, int radnoVremeDo, LocalDate datumZaposlenja) {
        super(ime, prezime, radnoVremeOd, radnoVremeDo);
        this.datumZaposlenja = datumZaposlenja;
    }

    public LocalDate getDatumZaposlenja() {
        return datumZaposlenja;
    }

    @Override
    public String toString() {
        return String.format("Asistent %s %s (%d-%d h), zaposlen od %s", getime(), getprezime(), getRadnoVremeOd(), getRadnoVremeDo(), getDatumZaposlenja());
    }
}