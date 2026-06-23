package Zaposleni;


public class Nastavnik {
    public String ime;
    public String prezime;
    public int radnoVremeOd;
    public int radnoVremeDo;

    public Nastavnik(String ime, String prezime, int radnoVremeOd, int radnoVremeDo) {
        this.ime = ime;
        this.prezime = prezime;
        this.radnoVremeOd = radnoVremeOd;
        this.radnoVremeDo = radnoVremeDo;
    }
    public String getime() {
        return ime;
    }
    public String getprezime() {
        return prezime;
    }
    public int getRadnoVremeOd(){
        return radnoVremeOd;
    }
    public int getRadnoVremeDo() {
        return radnoVremeDo;
    }
    @Override
    public String toString(){
        return String.format(getime() + " " + getprezime() + " " + getRadnoVremeOd() + " " + getRadnoVremeDo());
    }

}
