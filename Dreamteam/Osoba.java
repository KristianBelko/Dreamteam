/**
 * Jedna osoba. Pozná svoju polohu, zdravotný stav a počet dní choroby.
 *
 * @author Maksim Vasilev
 */
public class Osoba {
    private int x;
    private int y;
    private Stav stav;
    private int dniChoroby;

    /**
     * Vytvorí zdravú osobu na zadanom mieste.
     */
    public Osoba(int x, int y) {
        this.x = x;
        this.y = y;
        this.stav = Stav.ZDRAVY;
        this.dniChoroby = 0;
    }

    /**
     * Posunie osobu.
     */
    public void posun(int oX, int oY) {
        this.x = this.x + oX;
        this.y = this.y + oY;
    }

    /**
     * Nakazí osobu, ale iba ak je zdravá.
     */
    public void nakaz() {
        if (this.stav == Stav.ZDRAVY) {
            this.stav = Stav.NAKAZENY;
        }
    }

    /**
     * Vylieči osobu, ale iba ak je nakazená.
     */
    public void vyliec() {
        if (this.stav == Stav.NAKAZENY) {
            this.stav = Stav.VYLIECENY;
        }
    }

    /**
     * Pripočíta jeden deň choroby.
     */
    public void pridajDenChoroby() {
        this.dniChoroby++;
    }

    /**
     * Zistí, či je iná osoba najviac v zadanej vzdialenosti (Pytagorova veta).
     */
    public boolean jeBlizko(Osoba ina, int vzdialenost) {
        int rozdielX = this.x - ina.x;
        int rozdielY = this.y - ina.y;
        return rozdielX * rozdielX + rozdielY * rozdielY <= vzdialenost * vzdialenost;
    }

    /**
     * Nakreslí osobu na plátno farbou podľa jej stavu.
     */
    public void nakresli(Platno platno) {
        if (this.stav == Stav.ZDRAVY) {
            platno.nakresliKruh(this.x, this.y, "zelena");
        } else if (this.stav == Stav.NAKAZENY) {
            platno.nakresliKruh(this.x, this.y, "cervena");
        } else {
            platno.nakresliKruh(this.x, this.y, "modra");
        }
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

    /**
     * Vráti počet dní choroby.
     */
    public int getDniChoroby() {
        return this.dniChoroby;
    }
}
