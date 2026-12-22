import java.util.ArrayList;

/**
 * Ukladá počet nakazených za každý deň a kreslí z neho graf.
 *
 * @author Jakub Adámek
 */
public class Statistika {
    private static final int SIRKA_GRAFU = 500;
    private static final int VYSKA_GRAFU = 400;

    private ArrayList<Integer> nakazeni;

    /**
     * Vytvorí prázdnu štatistiku.
     */
    public Statistika() {
        this.nakazeni = new ArrayList<Integer>();
    }

    /**
     * Uloží počet nakazených v danom dni.
     */
    public void zaznamenaj(int pocet) {
        this.nakazeni.add(pocet);
    }

    /**
     * Nájde najväčší počet nakazených v jeden deň.
     */
    public int getMaximum() {
        int maximum = 0;
        for (int pocet : this.nakazeni) {
            if (pocet > maximum) {
                maximum = pocet;
            }
        }
        return maximum;
    }

    /**
     * Nakreslí stĺpcový graf. Najvyšší stĺpec má výšku celého grafu.
     */
    public void nakresliGraf(Platno platno) {
        platno.vymaz();
        int maximum = this.getMaximum();
        for (int x = 0; x < SIRKA_GRAFU; x++) {
            int den = x * this.nakazeni.size() / SIRKA_GRAFU;
            int vyska = this.nakazeni.get(den) * VYSKA_GRAFU / maximum;
            platno.nakresliStlpec(x, vyska);
        }
        platno.napis("Nakazení za " + this.nakazeni.size() + " dní, najviac naraz: " + maximum);
        platno.zobraz();
    }
}
