public abstract class Doktor {
    private String naziv;
    private String porodicnoIme;
    private String ustanovaRada;
    private String datumPocetkaRada;

    public Doktor() {
    }

    public Doktor(String naziv) {
        this.naziv = naziv;
    }

    public Doktor(String naziv, String porodicnoIme) {
        this.naziv = naziv;
        this.porodicnoIme = porodicnoIme;
    }

    public Doktor(String naziv, String porodicnoIme, String ustanovaRada) {
        this.naziv = naziv;
        this.porodicnoIme = porodicnoIme;
        this.ustanovaRada = ustanovaRada;
    }

    public Doktor(String naziv, String porodicnoIme, String ustanovaRada, String datumPocetkaRada) {
        this.naziv = naziv;
        this.porodicnoIme = porodicnoIme;
        this.ustanovaRada = ustanovaRada;
        this.datumPocetkaRada = datumPocetkaRada;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getPorodicnoIme() {
        return porodicnoIme;
    }

    public String getUstanovaRada() {
        return ustanovaRada;
    }

    public String getDatumPocetkaRada() {
        return datumPocetkaRada;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setPorodicnoIme(String porodicnoIme) {
        this.porodicnoIme = porodicnoIme;
    }

    public void setUstanovaRada(String ustanovaRada) {
        this.ustanovaRada = ustanovaRada;
    }

    public void setDatumPocetkaRada(String datumPocetkaRada) {
        this.datumPocetkaRada = datumPocetkaRada;
    }
}
