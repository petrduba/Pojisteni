package cz.itnetwork;

/**
 * Reprezentuje pojištěného a ověřuje základní údaje při jeho vytvoření.
 */
public record Pojistenec(String jmeno, String prijmeni, int vek, String telefon) {
    public static final int MAX_VEK = 150;

    public Pojistenec {
        jmeno = overNeprazdne(jmeno, "Jméno");
        prijmeni = overNeprazdne(prijmeni, "Příjmení");
        if (vek < 1 || vek > MAX_VEK) {
            throw new IllegalArgumentException("Věk musí být od 1 do " + MAX_VEK + " let.");
        }
        telefon = telefon == null ? "" : telefon.trim();
    }

    private static String overNeprazdne(String hodnota, String nazevPole) {
        if (hodnota == null || hodnota.isBlank()) {
            throw new IllegalArgumentException(nazevPole + " nesmí být prázdné.");
        }
        return hodnota.trim();
    }

    @Override
    public String toString() {
        return "%s %s, %d let, tel.: %s".formatted(jmeno, prijmeni, vek, telefon);
    }
}
