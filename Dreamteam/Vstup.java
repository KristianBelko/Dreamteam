import javax.swing.JOptionPane;

/**
 * Pomocná trieda: okná s tlačidlami, správami a zadávaním hodnôt.
 * Trieda JOptionPane z Javy zobrazí hotové okno a vráti, čo používateľ zvolil.
 *
 * @author Jakub Adámek
 */
public class Vstup {
    /**
     * Zobrazí text s tlačidlami. Vráti poradie stlačeného tlačidla od 0, po zavretí okna -1.
     */
    public int vyberTlacidlo(String text, String[] tlacidla) {
        return JOptionPane.showOptionDialog(null, text, "EPIDEM BASIC",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, tlacidla, tlacidla[0]);
    }

    /**
     * Zobrazí správu.
     */
    public void ukazSpravu(String text) {
        JOptionPane.showMessageDialog(null, text);
    }

    /**
     * Pýta si text, kým nie je prázdny. Po stlačení Cancel vráti null.
     */
    public String nacitajText(String otazka) {
        String text = JOptionPane.showInputDialog(null, otazka + ":");
        while (text != null && text.length() == 0) {
            this.ukazSpravu("Pole nesmie byť prázdne.");
            text = JOptionPane.showInputDialog(null, otazka + ":");
        }
        return text;
    }

    /**
     * Pýta si číslo, kým nie je správne. Po stlačení Cancel vráti pôvodnú hodnotu.
     */
    public int nacitajCislo(String otazka, int povodne, int min, int max) {
        while (true) {
            String text = JOptionPane.showInputDialog(null, otazka + " (" + min + " až " + max + "):", povodne);
            if (text == null) {
                return povodne;
            }
            if (this.jeCislo(text)) {
                int cislo = Integer.parseInt(text);
                if (cislo >= min && cislo <= max) {
                    return cislo;
                }
            }
            this.ukazSpravu("Zadajte celé číslo od " + min + " do " + max + ".");
        }
    }

    /**
     * Zistí, či text obsahuje iba číslice (1 až 4).
     */
    private boolean jeCislo(String text) {
        if (text.length() == 0 || text.length() > 4) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < '0' || text.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }
}
