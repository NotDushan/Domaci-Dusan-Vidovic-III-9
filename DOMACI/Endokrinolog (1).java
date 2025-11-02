public class Endokrinolog extends Doktor {
    private boolean baviSeDijabetesom;
    private String podrucjeSpecijalizacije;
    
    public Endokrinolog() {
    }
    
    public Endokrinolog(boolean baviSeDijabetesom) {
        this.baviSeDijabetesom = baviSeDijabetesom;
    }

    public Endokrinolog(boolean baviSeDijabetesom, String podrucjeSpecijalizacije) {
        this.baviSeDijabetesom = baviSeDijabetesom;
        this.podrucjeSpecijalizacije = podrucjeSpecijalizacije;
    }

    public Endokrinolog(String naziv, String porodicnoIme, boolean baviSeDijabetesom) {
        super(naziv, porodicnoIme);
        this.baviSeDijabetesom = baviSeDijabetesom;
    }

    public Endokrinolog(String naziv, String porodicnoIme, boolean baviSeDijabetesom, String podrucjeSpecijalizacije) {
        super(naziv, porodicnoIme);
        this.baviSeDijabetesom = baviSeDijabetesom;
        this.podrucjeSpecijalizacije = podrucjeSpecijalizacije;
    }

    public Endokrinolog(String naziv, String porodicnoIme, String ustanovaRada, String datumPocetkaRada,
                        boolean baviSeDijabetesom, String podrucjeSpecijalizacije) {
        super(naziv, porodicnoIme, ustanovaRada, datumPocetkaRada);
        this.baviSeDijabetesom = baviSeDijabetesom;
        this.podrucjeSpecijalizacije = podrucjeSpecijalizacije;
    }

    public boolean isBaviSeDijabetesom() {
        return baviSeDijabetesom;
    }

    public String getPodrucjeSpecijalizacije() {
        return podrucjeSpecijalizacije;
    }

    public void setBaviSeDijabetesom(boolean baviSeDijabetesom) {
        this.baviSeDijabetesom = baviSeDijabetesom;
    }

    public void setPodrucjeSpecijalizacije(String podrucjeSpecijalizacije) {
        this.podrucjeSpecijalizacije = podrucjeSpecijalizacije;
    }
}
