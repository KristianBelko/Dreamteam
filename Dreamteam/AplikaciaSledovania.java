import java.util.ArrayList;

/**
 * Spin-off: aplikácia, ktorá upozorní na nakazeného používateľa v okolí.
 *
 * @author Kristián Belko
 */
public class AplikaciaSledovania {
    private static final int VZDIALENOST_UPOZORNENIA = 25;

    private ArrayList<Pouzivatel> pouzivatelia;

    /**
     * Vytvorí aplikáciu bez používateľov.
     */
    public AplikaciaSledovania() {
        this.pouzivatelia = new ArrayList<Pouzivatel>();
    }

    /**
     * Zaregistruje používateľa. Ak už niekto má rovnaký e-mail, vráti null.
     */
    public Pouzivatel registruj(String meno, String email, String heslo) {
        for (Pouzivatel pouzivatel : this.pouzivatelia) {
            if (pouzivatel.getEmail().equals(email)) {
                return null;
            }
        }
        Pouzivatel novy = new Pouzivatel(meno, email, heslo);
        this.pouzivatelia.add(novy);
        return novy;
    }

    /**
     * Nájde používateľa podľa e-mailu a hesla. Ak údaje nesedia, vráti null.
     */
    public Pouzivatel prihlas(String email, String heslo) {
        for (Pouzivatel pouzivatel : this.pouzivatelia) {
            if (pouzivatel.maUdaje(email, heslo)) {
                return pouzivatel;
            }
        }
        return null;
    }

    /**
     * Spočíta nakazených používateľov do 25 metrov od zadaného používateľa.
     */
    public int getPocetNakazenychVOkoli(Pouzivatel ja) {
        int pocet = 0;
        for (Pouzivatel iny : this.pouzivatelia) {
            if (iny != ja && iny.getStav() == Stav.NAKAZENY && ja.jeBlizko(iny, VZDIALENOST_UPOZORNENIA)) {
                pocet++;
            }
        }
        return pocet;
    }

    /**
     * Spočíta používateľov v zadanom stave.
     */
    public int getPocet(Stav stav) {
        int pocet = 0;
        for (Pouzivatel pouzivatel : this.pouzivatelia) {
            if (pouzivatel.getStav() == stav) {
                pocet++;
            }
        }
        return pocet;
    }
}
