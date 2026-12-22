import java.util.ArrayList;

/**
 * Upozornenia v simulácii: nájde osoby, ktoré sú blízko nakazeného.
 *
 * @author Jakub Adámek
 */
public class SledovanieKontaktov {
    private static final int VZDIALENOST_UPOZORNENIA = 25;

    /**
     * Zistí, či má osoba dostať upozornenie.
     */
    public boolean maUpozornenie(Osoba osoba, ArrayList<Osoba> vsetci) {
        if (osoba.getStav() == Stav.NAKAZENY) {
            return false;
        }
        for (Osoba ina : vsetci) {
            if (ina.getStav() == Stav.NAKAZENY && osoba.jeBlizko(ina, VZDIALENOST_UPOZORNENIA)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Nakreslí krúžok okolo upozornených osôb a vráti ich počet.
     */
    public int upozorni(ArrayList<Osoba> vsetci, Platno platno) {
        int pocet = 0;
        for (Osoba osoba : vsetci) {
            if (this.maUpozornenie(osoba, vsetci)) {
                platno.nakresliKruzok(osoba.getX(), osoba.getY());
                pocet++;
            }
        }
        return pocet;
    }
}
