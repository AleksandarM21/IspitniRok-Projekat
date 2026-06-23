package Prostorija;

public class Sala {
    private static int counter = 1;
    private int id;
    private String naziv;
    private String tip;
    private int maksBrojOsoba;

    public Sala(String naziv, String tip, int maksBrojOsoba) {
        this.id = counter++;
        this.naziv = naziv;
        this.tip = tip;
        this.maksBrojOsoba = maksBrojOsoba;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getTip() {
        return tip;
    }

    public int getMaksBrojOsoba() {
        return maksBrojOsoba;
    }

    @Override
    public String toString() {
        return String.format("%d. %s (%s) - maksimalan broj osoba: %d", id, getNaziv(), getTip(), getMaksBrojOsoba());
    }
}
