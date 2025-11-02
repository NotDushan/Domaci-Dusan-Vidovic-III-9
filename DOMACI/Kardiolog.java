public class Kardiolog extends Doktor {
    private int brojIzvedenihOperacija;
    private boolean posedujeEhoAparat;
    
    public Kardiolog() {
    }

    public Kardiolog(int brojIzvedenihOperacija) {
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
    }

    public Kardiolog(int brojIzvedenihOperacija, boolean posedujeEhoAparat) {
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
        this.posedujeEhoAparat = posedujeEhoAparat;
    }

    public Kardiolog(String naziv, String porodicnoIme, int brojIzvedenihOperacija) {
        super(naziv, porodicnoIme);
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
    }

    public Kardiolog(String naziv, String porodicnoIme, int brojIzvedenihOperacija, boolean posedujeEhoAparat) {
        super(naziv, porodicnoIme);
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
        this.posedujeEhoAparat = posedujeEhoAparat;
    }

    public Kardiolog(String naziv, String porodicnoIme, String ustanovaRada, String datumPocetkaRada,
                     int brojIzvedenihOperacija, boolean posedujeEhoAparat) {
        super(naziv, porodicnoIme, ustanovaRada, datumPocetkaRada);
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
        this.posedujeEhoAparat = posedujeEhoAparat;
    }

    public int getBrojIzvedenihOperacija() {
        return brojIzvedenihOperacija;
    }

    public boolean isPosedujeEhoAparat() {
        return posedujeEhoAparat;
    }

    public void setBrojIzvedenihOperacija(int brojIzvedenihOperacija) {
        this.brojIzvedenihOperacija = brojIzvedenihOperacija;
    }

    public void setPosedujeEhoAparat(boolean posedujeEhoAparat) {
        this.posedujeEhoAparat = posedujeEhoAparat;
    }
}
