import java.util.ArrayList;
import java.util.Random;

/**
 * Uzavretá skupina osôb. Stará sa o pohyb, nákazu a uzdravovanie.
 *
 * @author Maksim Vasilev
 */
public class Populacia {
    private static final int VELKOST_PLOCHY = 500;
    private static final int MAX_KROK = 12;
    private static final int VZDIALENOST_NAKAZY = 20;

    private ArrayList<Osoba> osoby;
    private Random nahoda;

    /**
     * Vytvorí osoby na náhodných miestach. Prvá z nich je nakazená.
     */
    public Populacia(int pocetLudi) {
        this.osoby = new ArrayList<Osoba>();
        this.nahoda = new Random();
        for (int i = 0; i < pocetLudi; i++) {
            int x = this.nahoda.nextInt(VELKOST_PLOCHY + 1);
            int y = this.nahoda.nextInt(VELKOST_PLOCHY + 1);
            this.osoby.add(new Osoba(x, y));
        }
        this.osoby.get(0).nakaz();
    }

    /**
     * Posunie každú osobu o malý náhodný krok. Od okraja sa osoba odrazí.
     */
    public void pohniVsetkych() {
        for (Osoba osoba : this.osoby) {
            int oX = this.nahoda.nextInt(2 * MAX_KROK + 1) - MAX_KROK;
            int oY = this.nahoda.nextInt(2 * MAX_KROK + 1) - MAX_KROK;
            if (osoba.getX() + oX < 0 || osoba.getX() + oX > VELKOST_PLOCHY) {
                oX = -oX;
            }
            if (osoba.getY() + oY < 0 || osoba.getY() + oY > VELKOST_PLOCHY) {
                oY = -oY;
            }
            osoba.posun(oX, oY);
        }
    }

    /**
     * Nakazené osoby môžu nakaziť zdravé osoby, ktoré sú blízko.
     * Nových nakazených si najprv odložíme, aby nešírili nákazu ešte v ten istý deň.
     */
    public void sirNakazu(int sancaNakazy) {
        ArrayList<Osoba> novoNakazeni = new ArrayList<Osoba>();
        for (Osoba chory : this.osoby) {
            for (Osoba zdravy : this.osoby) {
                if (chory.getStav() == Stav.NAKAZENY && zdravy.getStav() == Stav.ZDRAVY) {
                    if (chory.jeBlizko(zdravy, VZDIALENOST_NAKAZY) && this.nahoda.nextInt(100) < sancaNakazy) {
                        novoNakazeni.add(zdravy);
                    }
                }
            }
        }
        for (Osoba osoba : novoNakazeni) {
            osoba.nakaz();
        }
    }

    /**
     * Kto je chorý aspoň zadaný počet dní, môže sa so zadanou šancou vyliečiť.
     */
    public void liecVsetkych(int sancaUzdravenia, int dobaChoroby) {
        for (Osoba osoba : this.osoby) {
            if (osoba.getStav() == Stav.NAKAZENY) {
                osoba.pridajDenChoroby();
                if (osoba.getDniChoroby() >= dobaChoroby && this.nahoda.nextInt(100) < sancaUzdravenia) {
                    osoba.vyliec();
                }
            }
        }
    }

    /**
     * Spočíta osoby v zadanom stave.
     */
    public int getPocet(Stav stav) {
        int pocet = 0;
        for (Osoba osoba : this.osoby) {
            if (osoba.getStav() == stav) {
                pocet++;
            }
        }
        return pocet;
    }

    /**
     * Nakreslí všetky osoby.
     */
    public void nakresli(Platno platno) {
        for (Osoba osoba : this.osoby) {
            osoba.nakresli(platno);
        }
    }

    /**
     * Vráti zoznam všetkých osôb.
     */
    public ArrayList<Osoba> getOsoby() {
        return this.osoby;
    }
}
