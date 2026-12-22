/**
 * Používateľ aplikácie na sledovanie kontaktov (spin-off).
 *
 * @author Kristián Belko
 */
public class Pouzivatel {
    private String meno;
    private String email;
    private String heslo;
    private int x;
    private int y;
    private Stav stav;

    /**
     * Vytvorí zdravého používateľa na polohe 0, 0.
     */
    public Pouzivatel(String meno, String email, String heslo) {
        this.meno = meno;
        this.email = email;
        this.heslo = heslo;
        this.x = 0;
        this.y = 0;
        this.stav = Stav.ZDRAVY;
    }

    /**
     * Zistí, či zadané prihlasovacie údaje patria tomuto používateľovi.
     */
    public boolean maUdaje(String email, String heslo) {
        return this.email.equals(email) && this.heslo.equals(heslo);
    }

    /**
     * Zapíše výsledok testu. Negatívny test po chorobe znamená vyliečenie.
     */
    public void nahlasTest(boolean pozitivny) {
        if (pozitivny) {
            this.stav = Stav.NAKAZENY;
        } else if (this.stav == Stav.NAKAZENY) {
            this.stav = Stav.VYLIECENY;
        }
    }

    /**
     * Nastaví polohu v metroch.
     */
    public void setPoloha(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Zistí, či je iný používateľ najviac v zadanej vzdialenosti.
     */
    public boolean jeBlizko(Pouzivatel iny, int vzdialenost) {
        int rozdielX = this.x - iny.x;
        int rozdielY = this.y - iny.y;
        return rozdielX * rozdielX + rozdielY * rozdielY <= vzdialenost * vzdialenost;
    }

    /**
     * Vráti meno používateľa.
     */
    public String getMeno() {
        return this.meno;
    }

    /**
     * Vráti e-mail používateľa.
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * Vráti vodorovnú polohu.
     */
    public int getX() {
        return this.x;
    }

    /**
     * Vráti zvislú polohu.
     */
    public int getY() {
        return this.y;
    }

    /**
     * Vráti zdravotný stav.
     */
    public Stav getStav() {
        return this.stav;
    }
}
