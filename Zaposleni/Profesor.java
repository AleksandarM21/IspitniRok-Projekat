package Zaposleni;

import java.time.LocalDate;


public class Profesor extends Nastavnik {
    private String titula;
    private LocalDate datumZaposlenja;

    public Profesor(String ime, String prezime, int radnoVremeOd, int radnoVremeDo, String titula, LocalDate datumZaposlenja) {
        super(ime, prezime, radnoVremeOd, radnoVremeDo);
        this.titula = titula;
        this.datumZaposlenja = datumZaposlenja;
    }

    public String getTitula() {
        return titula;
    }

    public LocalDate getDatumZaposlenja() {
        return datumZaposlenja;
    }

    @Override
    public String toString() {
        return String.format("Prof. %s %s (%d-%d h), %s, zaposlen od %s", getTitula(), getime(), getRadnoVremeOd(), getRadnoVremeDo(), getprezime(), getDatumZaposlenja());
    }
}




