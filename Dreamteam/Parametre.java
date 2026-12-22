/**
 * Nastavenia jednej simulácie. Objekt je nemeniteľný:
 * pri zmene nastavení sa vytvorí nový.
 *
 * @author Vadym Novikov
 */
public class Parametre {
    private final int pocetLudi;
    private final int sancaNakazy;
    private final int sancaUzdravenia;
    private final int dobaChoroby;

    /**
     * Vytvorí nastavenia. Šance sú v percentách, doba choroby v dňoch.
     */
    public Parametre(int pocetLudi, int sancaNakazy, int sancaUzdravenia, int dobaChoroby) {
        this.pocetLudi = pocetLudi;
        this.sancaNakazy = sancaNakazy;
        this.sancaUzdravenia = sancaUzdravenia;
        this.dobaChoroby = dobaChoroby;
    }

    /**
     * Vráti počet ľudí.
     */
    public int getPocetLudi() {
        return this.pocetLudi;
    }

    /**
     * Vráti šancu nákazy v percentách.
     */
    public int getSancaNakazy() {
        return this.sancaNakazy;
    }

    /**
     * Vráti šancu uzdravenia v percentách.
     */
    public int getSancaUzdravenia() {
        return this.sancaUzdravenia;
    }

    /**
     * Vráti dobu choroby v dňoch.
     */
    public int getDobaChoroby() {
        return this.dobaChoroby;
    }
}
