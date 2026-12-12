package cz.itnetwork;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Spravuje seznam pojištěných a poskytuje operace nad evidencí.
 */
public class EvidencePojistencu {
    private final List<Pojistenec> pojistenci = new ArrayList<>();

    /**
     * Přidá pojištěného do evidence.
     *
     * @param pojistenec pojištěný, nesmí být prázdný nebo null
     */
    public void pridej(Pojistenec pojistenec) {
        pojistenci.add(Objects.requireNonNull(pojistenec, "Pojištěnec nesmí být null."));
    }

    /**
     * Vrátí nemodifikovatelný seznam všech pojištěných.
     */
    public List<Pojistenec> vratVsechny() {
        return List.copyOf(pojistenci);
    }

    /**
     * Vyhledá pojištěné podle jména a příjmení bez ohledu na velikost písmen.
     * Prázdný filtr neomezuje příslušnou část vyhledávání.
     */
    public List<Pojistenec> najdi(String jmeno, String prijmeni) {
        String hledaneJmeno = jmeno == null ? "" : jmeno.trim();
        String hledanePrijmeni = prijmeni == null ? "" : prijmeni.trim();

        return pojistenci.stream()
                .filter(p -> hledaneJmeno.isEmpty() || p.jmeno().equalsIgnoreCase(hledaneJmeno))
                .filter(p -> hledanePrijmeni.isEmpty() || p.prijmeni().equalsIgnoreCase(hledanePrijmeni))
                .toList();
    }
}