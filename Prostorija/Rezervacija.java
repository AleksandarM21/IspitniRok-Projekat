package Prostorija;
import Zaposleni.*;
public class Rezervacija {
    private Sala sala;
    private Nastavnik zaposleni;
    private String predmet;
    private String vreme;

    public Rezervacija(Sala sala, Nastavnik zaposleni, String predmet, String vreme) {
        this.sala = sala;
        this.zaposleni = zaposleni;
        this.predmet = predmet;
        this.vreme = vreme;
    }

    public Sala getSala() {
        return sala;
    }

    public Nastavnik getZaposleni() {
        return zaposleni;
    }

    public String getPredmet() {
        return predmet;
    }

    public String getVreme() {
        return vreme;
    }

    @Override
    public String toString() {
        return String.format("%s\n%s\n%s - %s", getPredmet(), getZaposleni().toString(), getSala().toString(), getVreme());
    }
}