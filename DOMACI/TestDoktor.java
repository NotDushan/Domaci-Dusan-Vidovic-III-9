public class TestDoktori {
    public static void main(String[] args) {
        
        Nefrolog nefrologA = new Nefrolog("Luka", "Lukić", "Opšta bolnica", "12.02.2021.", 45, "Hemodijalizni aparat");
        Nefrolog nefrologB = new Nefrolog("Sara", "Savić", 28);

        Endokrinolog endokrinologA = new Endokrinolog("Milan", "Milinković", true, "Dijabetes");
        Endokrinolog endokrinologB = new Endokrinolog();
        endokrinologB.setIme("Tanja");
        endokrinologB.setPrezime("Tasić");
        endokrinologB.setUstanova("Privatna klinika");
        endokrinologB.setDatumPocetkaRada("05.05.2020.");
        endokrinologB.setBaviSeDijabetesom(false);
        endokrinologB.setPodrucjeSpecijalizacije("Hormonske bolesti");

        Kardiolog kardiologA = new Kardiolog(120, true);
        Kardiolog kardiologB = new Kardiolog(160);
        kardiologB.setIme("Nemanja");
        kardiologB.setPrezime("Novak");
        kardiologB.setUstanova("Kardiološki centar");
        kardiologB.setDatumPocetkaRada("18.08.2018.");
        kardiologB.setPosedujeEhoAparat(true);

        System.out.println("=== INFORMACIJE O DOKTORIMA ===\n");

        System.out.println("NEFROLOG A (svi podaci):");
        System.out.println("Ime: " + nefrologA.getNaziv());
        System.out.println("Prezime: " + nefrologA.getPorodicnoIme());
        System.out.println("Ustanova: " + nefrologA.getUstanovaRada());
        System.out.println("Datum početka rada: " + nefrologA.getDatumPocetkaRada());
        System.out.println("Broj pacijenata: " + nefrologA.getBrojLecenihPacijenata());
        System.out.println("Specijalni aparat: " + nefrologA.getNazivSpecijalnogAparata());
        System.out.println();

        System.out.println("NEFROLOG B (3 parametra):");
        System.out.println("Ime: " + nefrologB.getNaziv());
        System.out.println("Prezime: " + nefrologB.getPorodicnoIme());
        System.out.println("Broj pacijenata: " + nefrologB.getBrojLecenihPacijenata());
        System.out.println();

        System.out.println("ENDOKRINOLOG A (4 parametra):");
        System.out.println("Ime: " + endokrinologA.getNaziv());
        System.out.println("Prezime: " + endokrinologA.getPorodicnoIme());
        System.out.println("Bavi se dijabetesom: " + endokrinologA.isBaviSeDijabetesom());
        System.out.println("Specijalizacija: " + endokrinologA.getPodrucjeSpecijalizacije());
        System.out.println();

        System.out.println("ENDOKRINOLOG B (seteri):");
        System.out.println("Ime: " + endokrinologB.getNaziv());
        System.out.println("Prezime: " + endokrinologB.getPorodicnoIme());
        System.out.println("Ustanova: " + endokrinologB.getUstanovaRada());
        System.out.println("Datum početka rada: " + endokrinologB.getDatumPocetkaRada());
        System.out.println("Bavi se dijabetesom: " + endokrinologB.isBaviSeDijabetesom());
        System.out.println("Specijalizacija: " + endokrinologB.getPodrucjeSpecijalizacije());
        System.out.println();

        System.out.println("KARDIOLOG A (2 parametra):");
        System.out.println("Broj operacija: " + kardiologA.getBrojIzvedenihOperacija());
        System.out.println("Poseduje eho aparat: " + kardiologA.isPosedujeEhoAparat());
        System.out.println();

        System.out.println("KARDIOLOG B (1 parametar + seteri):");
        System.out.println("Ime: " + kardiologB.getNaziv());
        System.out.println("Prezime: " + kardiologB.getPorodicnoIme());
        System.out.println("Ustanova: " + kardiologB.getUstanovaRada());
        System.out.println("Datum početka rada: " + kardiologB.getDatumPocetkaRada());
        System.out.println("Broj operacija: " + kardiologB.getBrojIzvedenihOperacija());
        System.out.println("Poseduje eho aparat: " + kardiologB.isPosedujeEhoAparat());
    }
}
