/**
 * Jedna simulácia epidémie. Spája populáciu, štatistiku a plátno.
 *
 * @author Maksim Vasilev
 */
public class Simulacia {
    private static final int MAX_DNI = 1000;

    private Parametre parametre;
    private Populacia populacia;
    private Statistika statistika;
    private SledovanieKontaktov sledovanie;
    private Platno platno;
    private int den;

    /**
     * Vytvorí novú simuláciu podľa nastavení.
     */
    public Simulacia(Parametre parametre, Platno platno) {
        this.parametre = parametre;
        this.platno = platno;
        this.populacia = new Populacia(parametre.getPocetLudi());
        this.statistika = new Statistika();
        this.sledovanie = new SledovanieKontaktov();
        this.den = 0;
        this.statistika.zaznamenaj(this.populacia.getPocet(Stav.NAKAZENY));
    }

    /**
     * Vykoná jeden deň: pohyb, nákaza, liečenie a záznam.
     */
    public void vykonajDen() {
        this.populacia.pohniVsetkych();
        this.populacia.sirNakazu(this.parametre.getSancaNakazy());
        this.populacia.liecVsetkych(this.parametre.getSancaUzdravenia(), this.parametre.getDobaChoroby());
        this.statistika.zaznamenaj(this.populacia.getPocet(Stav.NAKAZENY));
        this.den++;
    }

    /**
     * Opakuje dni, kým je niekto nakazený (najviac MAX_DNI).
     */
    public void spusti() {
        while (!this.jeKoniec()) {
            this.vykonajDen();
            this.nakresli();
            this.platno.pockaj(30);
        }
    }

    /**
     * Zistí, či simulácia skončila.
     */
    public boolean jeKoniec() {
        return this.populacia.getPocet(Stav.NAKAZENY) == 0 || this.den >= MAX_DNI;
    }

    /**
     * Nakreslí aktuálny stav na plátno.
     */
    public void nakresli() {
        this.platno.vymaz();
        this.populacia.nakresli(this.platno);
        int upozorneni = this.sledovanie.upozorni(this.populacia.getOsoby(), this.platno);
        this.platno.napis(this.getVysledok() + "   Upozornení: " + upozorneni);
        this.platno.zobraz();
    }

    /**
     * Vráti text s aktuálnymi počtami.
     */
    public String getVysledok() {
        return "Deň: " + this.den
            + "   Zdraví: " + this.populacia.getPocet(Stav.ZDRAVY)
            + "   Nakazení: " + this.populacia.getPocet(Stav.NAKAZENY)
            + "   Vyliečení: " + this.populacia.getPocet(Stav.VYLIECENY);
    }

    /**
     * Vráti štatistiku simulácie.
     */
    public Statistika getStatistika() {
        return this.statistika;
    }
}
