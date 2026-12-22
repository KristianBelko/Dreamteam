/**
 * Menu pre aplikáciu na sledovanie kontaktov (spin-off).
 *
 * @author Kristián Belko
 */
public class MenuAplikacie {
    private AplikaciaSledovania aplikacia;
    private Pouzivatel prihlaseny;
    private Vstup vstup;

    /**
     * Pripraví aplikáciu s jedným ukážkovým nakazeným používateľom na polohe 100, 100.
     */
    public MenuAplikacie() {
        this.aplikacia = new AplikaciaSledovania();
        this.prihlaseny = null;
        this.vstup = new Vstup();
        Pouzivatel ukazkovy = this.aplikacia.registruj("Ukážka", "ukazka@test.sk", "1234");
        ukazkovy.setPoloha(100, 100);
        ukazkovy.nahlasTest(true);
    }

    /**
     * Zobrazuje menu, kým používateľ nezvolí Späť alebo okno nezavrie.
     */
    public void spusti() {
        boolean bezi = true;
        while (bezi) {
            if (this.prihlaseny == null) {
                bezi = this.ukazUvod();
            } else {
                bezi = this.ukazUcet();
            }
        }
    }

    /**
     * Menu pred prihlásením. Vráti false, ak sa má aplikácia zavrieť.
     */
    private boolean ukazUvod() {
        String[] tlacidla = {"Registrácia", "Prihlásenie", "Späť"};
        int volba = this.vstup.vyberTlacidlo(this.getPocty(), tlacidla);
        if (volba == 0) {
            this.registruj();
        } else if (volba == 1) {
            this.prihlas();
        } else {
            return false;
        }
        return true;
    }

    /**
     * Menu po prihlásení. Vráti false, ak sa má aplikácia zavrieť.
     */
    private boolean ukazUcet() {
        String[] tlacidla = {"Zmeniť polohu", "Pozitívny test", "Negatívny test", "Odhlásiť", "Späť"};
        int volba = this.vstup.vyberTlacidlo(this.getUcet(), tlacidla);
        if (volba == 0) {
            int x = this.vstup.nacitajCislo("Poloha X v metroch", this.prihlaseny.getX(), 0, 1000);
            int y = this.vstup.nacitajCislo("Poloha Y v metroch", this.prihlaseny.getY(), 0, 1000);
            this.prihlaseny.setPoloha(x, y);
        } else if (volba == 1) {
            this.prihlaseny.nahlasTest(true);
        } else if (volba == 2) {
            this.prihlaseny.nahlasTest(false);
        } else if (volba == 3) {
            this.prihlaseny = null;
        } else {
            return false;
        }
        return true;
    }

    /**
     * Načíta údaje a zaregistruje používateľa.
     */
    private void registruj() {
        String meno = this.vstup.nacitajText("Meno a priezvisko");
        if (meno == null) {
            return;
        }
        String email = this.vstup.nacitajText("E-mail");
        if (email == null) {
            return;
        }
        String heslo = this.vstup.nacitajText("Heslo (len na skúšku, bude viditeľné)");
        if (heslo == null) {
            return;
        }
        this.prihlaseny = this.aplikacia.registruj(meno, email, heslo);
        if (this.prihlaseny == null) {
            this.vstup.ukazSpravu("Tento e-mail je už zaregistrovaný.");
        }
    }

    /**
     * Načíta údaje a prihlási používateľa.
     */
    private void prihlas() {
        String email = this.vstup.nacitajText("E-mail");
        if (email == null) {
            return;
        }
        String heslo = this.vstup.nacitajText("Heslo");
        if (heslo == null) {
            return;
        }
        this.prihlaseny = this.aplikacia.prihlas(email, heslo);
        if (this.prihlaseny == null) {
            this.vstup.ukazSpravu("Nesprávny e-mail alebo heslo.");
        }
    }

    /**
     * Pripraví text s počtami nakazených a vyliečených.
     */
    private String getPocty() {
        return "Sledovanie kontaktov"
            + "\nNakazení používatelia: " + this.aplikacia.getPocet(Stav.NAKAZENY)
            + "\nVyliečení používatelia: " + this.aplikacia.getPocet(Stav.VYLIECENY) + "\n\n";
    }

    /**
     * Pripraví text s účtom používateľa a upozornením.
     */
    private String getUcet() {
        String text = this.getPocty() + "Prihlásený: " + this.prihlaseny.getMeno()
            + "\nVáš stav: " + this.getNazovStavu(this.prihlaseny.getStav())
            + "\nVaša poloha: " + this.prihlaseny.getX() + ", " + this.prihlaseny.getY();
        int pocet = this.aplikacia.getPocetNakazenychVOkoli(this.prihlaseny);
        if (pocet > 0) {
            text = text + "\n\nPOZOR! Nakazení do 25 metrov od vás: " + pocet;
        } else {
            text = text + "\n\nVo vašom okolí nie je nikto nakazený.";
        }
        return text + "\n\n";
    }

    /**
     * Vráti slovenský názov stavu.
     */
    private String getNazovStavu(Stav stav) {
        if (stav == Stav.NAKAZENY) {
            return "nakazený";
        } else if (stav == Stav.VYLIECENY) {
            return "vyliečený";
        }
        return "zdravý";
    }
}
