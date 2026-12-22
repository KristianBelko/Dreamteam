import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Pomocná trieda: okno, do ktorého sa kreslí.
 * Kreslí sa najprv do obrázka "kresba" a metóda zobraz() ho naraz ukáže v okne.
 *
 * @author Maksim Vasilev
 */
public class Platno {
    private static final int SIRKA = 540;
    private static final int VYSKA = 580;
    private static final int OKRAJ = 20;

    private JFrame okno;
    private JLabel plocha;
    private BufferedImage kresba;
    private BufferedImage obraz;
    private Graphics pero;

    /**
     * Pripraví okno, ale ešte ho neukáže.
     */
    public Platno() {
        this.kresba = new BufferedImage(SIRKA, VYSKA, BufferedImage.TYPE_INT_RGB);
        this.obraz = new BufferedImage(SIRKA, VYSKA, BufferedImage.TYPE_INT_RGB);
        this.pero = this.kresba.getGraphics();
        this.plocha = new JLabel(new ImageIcon(this.obraz));
        this.okno = new JFrame("EPIDEM BASIC");
        this.okno.add(this.plocha);
        this.okno.pack();
    }

    /**
     * Ukáže okno.
     */
    public void otvor() {
        this.okno.setVisible(true);
    }

    /**
     * Zavrie okno.
     */
    public void zavri() {
        this.okno.dispose();
    }

    /**
     * Vymaže kresbu a nakreslí prázdnu plochu.
     */
    public void vymaz() {
        this.pero.setColor(Color.WHITE);
        this.pero.fillRect(0, 0, SIRKA, VYSKA);
        this.pero.setColor(Color.LIGHT_GRAY);
        this.pero.drawRect(OKRAJ / 2, OKRAJ / 2, SIRKA - OKRAJ, SIRKA - OKRAJ);
    }

    /**
     * Nakreslí osobu ako kruh. Farby: "zelena", "cervena", "modra".
     */
    public void nakresliKruh(int x, int y, String farba) {
        if (farba.equals("cervena")) {
            this.pero.setColor(Color.RED);
        } else if (farba.equals("modra")) {
            this.pero.setColor(Color.BLUE);
        } else {
            this.pero.setColor(new Color(0, 150, 0));
        }
        this.pero.fillOval(OKRAJ + x - 4, OKRAJ + y - 4, 9, 9);
    }

    /**
     * Nakreslí oranžový krúžok okolo upozornenej osoby.
     */
    public void nakresliKruzok(int x, int y) {
        this.pero.setColor(Color.ORANGE);
        this.pero.drawOval(OKRAJ + x - 8, OKRAJ + y - 8, 16, 16);
    }

    /**
     * Nakreslí jeden stĺpec grafu.
     */
    public void nakresliStlpec(int x, int vyska) {
        this.pero.setColor(Color.RED);
        this.pero.drawLine(OKRAJ + x, SIRKA - OKRAJ, OKRAJ + x, SIRKA - OKRAJ - vyska);
    }

    /**
     * Napíše text pod plochu.
     */
    public void napis(String text) {
        this.pero.setColor(Color.BLACK);
        this.pero.drawString(text, OKRAJ, VYSKA - OKRAJ);
    }

    /**
     * Ukáže hotovú kresbu v okne.
     */
    public void zobraz() {
        this.obraz.getGraphics().drawImage(this.kresba, 0, 0, null);
        this.plocha.repaint();
    }

    /**
     * Počká zadaný počet milisekúnd, aby bolo vidieť pohyb.
     */
    public void pockaj(int milisekundy) {
        try {
            Thread.sleep(milisekundy);
        } catch (InterruptedException e) {
            return;
        }
    }
}
