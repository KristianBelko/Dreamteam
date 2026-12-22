/**
 * Hlavné menu programu.
 *
 * @author Maksim Vasilev
 */
public class Menu {
    private Parametre parametre;
    private Simulacia simulacia;
    private Platno platno;
    private Vstup vstup;
    private MenuAplikacie menuAplikacie;

    /**
     * Pripraví predvolené nastavenia, plátno a aplikáciu.
     */
    public Menu() {
        this.parametre = new Parametre(200, 50, 20, 30);
        this.simulacia = null;
        this.platno = new Platno();
        this.vstup = new Vstup();
        this.menuAplikacie = new MenuAplikacie();
    }

    /**
     * Zobrazuje menu, kým používateľ nezvolí Koniec alebo okno nezavrie.
     */
    public void spusti() {
        String[] tlacidla = {"Spustiť", "Nastavenia", "Graf", "Aplikácia", "Koniec"};
        boolean bezi = true;
        while (bezi) {
            int volba = this.vstup.vyberTlacidlo(this.getText(), tlacidla);
            if (volba == 0) {
                this.spustiSimulaciu();
            } else if (volba == 1) {
                this.zmenNastavenia();
            } else if (volba == 2) {
                this.ukazGraf();
            } else if (volba == 3) {
                this.menuAplikacie.spusti();
            } else {
                bezi = false;
            }
        }
        this.platno.zavri();
    }

    /**
     * Vytvorí a spustí novú simuláciu.
     */
    private void spustiSimulaciu() {
        this.platno.otvor();
        this.simulacia = new Simulacia(this.parametre, this.platno);
        this.simulacia.spusti();
    }

    /**
     * Načíta nové nastavenia od používateľa.
     */
    private void zmenNastavenia() {
        int ludia = this.vstup.nacitajCislo("Počet ľudí", this.parametre.getPocetLudi(), 10, 500);
        int nakaza = this.vstup.nacitajCislo("Šanca nákazy v %", this.parametre.getSancaNakazy(), 0, 100);
        int uzdravenie = this.vstup.nacitajCislo("Šanca uzdravenia v %", this.parametre.getSancaUzdravenia(), 1, 100);
        int doba = this.vstup.nacitajCislo("Doba choroby v dňoch", this.parametre.getDobaChoroby(), 1, 100);
        this.parametre = new Parametre(ludia, nakaza, uzdravenie, doba);
    }

    /**
     * Nakreslí graf poslednej simulácie.
     */
    private void ukazGraf() {
        if (this.simulacia == null) {
            this.vstup.ukazSpravu("Najprv spustite simuláciu.");
        } else {
            this.platno.otvor();
            this.simulacia.getStatistika().nakresliGraf(this.platno);
        }
    }

    /**
     * Pripraví text hlavného menu.
     */
    private String getText() {
        String text = "Počet ľudí: " + this.parametre.getPocetLudi()
            + "\nŠanca nákazy: " + this.parametre.getSancaNakazy() + " %"
            + "\nŠanca uzdravenia: " + this.parametre.getSancaUzdravenia() + " %"
            + "\nDoba choroby: " + this.parametre.getDobaChoroby() + " dní";
        if (this.simulacia != null) {
            text = text + "\n\nPosledná simulácia:\n" + this.simulacia.getVysledok();
        }
        return text + "\n\n";
    }
}
