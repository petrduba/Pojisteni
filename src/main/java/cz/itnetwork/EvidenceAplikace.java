package cz.itnetwork;

import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * Řídí textové uživatelské rozhraní evidence pojištěných.
 */
public class EvidenceAplikace {
    private final EvidencePojistencu evidence;
    private final Scanner scanner = new Scanner(System.in);

    public EvidenceAplikace(EvidencePojistencu evidence) {
        this.evidence = Objects.requireNonNull(evidence, "Evidence nesmí být null.");
    }

    public void spust() {
        while (true) {
            vypisMenu();
            switch (nactiCeleCislo("Zvolte možnost: ")) {
                case 1 -> pridejPojistence();
                case 2 -> vypisSeznam(evidence.vratVsechny(), "Evidence neobsahuje žádné pojištěné.");
                case 3 -> vyhledejPojistence();
                case 4 -> {
                    System.out.println("Ukončuji aplikaci.");
                    return;
                }
                default -> System.out.println("Neplatná volba.");
            }
            System.out.println();
        }
    }

    private void vypisMenu() {
        System.out.println("""
                -------------------------------
                Evidence pojištěných
                -------------------------------
                1 - Přidat nového pojištěnce
                2 - Vypsat všechny pojištěné
                3 - Vyhledat pojištěného
                4 - Konec""");
    }

    private void pridejPojistence() {
        System.out.println("\nZadejte údaje pojištěného:");
        String jmeno = nactiNeprazdnyText("Jméno: ");
        String prijmeni = nactiNeprazdnyText("Příjmení: ");
        int vek = nactiVek();
        String telefon = nactiText("Telefonní číslo: ");

        evidence.pridej(new Pojistenec(jmeno, prijmeni, vek, telefon));
        System.out.println("\nPojištěnec byl přidán.");
    }

    private void vyhledejPojistence() {
        String jmeno = nactiNeprazdnyText("Zadejte jméno: ");
        String prijmeni = nactiNeprazdnyText("Zadejte příjmení: ");
        vypisSeznam(evidence.najdi(jmeno, prijmeni), "Pojištěný nebyl nalezen.");
    }

    private void vypisSeznam(List<Pojistenec> seznam, String prazdnaZprava) {
        System.out.println();
        if (seznam.isEmpty()) {
            System.out.println(prazdnaZprava);
        } else {
            seznam.forEach(System.out::println);
        }
    }

    private int nactiVek() {
        int vek;
        while ((vek = nactiCeleCislo("Věk: ")) < 1 || vek > Pojistenec.MAX_VEK) {
            System.out.println("Věk musí být celé číslo od 1 do " + Pojistenec.MAX_VEK + ".");
        }
        return vek;
    }

    private String nactiNeprazdnyText(String vyzva) {
        String text;
        while ((text = nactiText(vyzva)).isBlank()) {
            System.out.println("Toto pole nesmí být prázdné.");
        }
        return text;
    }

    private String nactiText(String vyzva) {
        System.out.print(vyzva);
        return scanner.nextLine().trim();
    }

    private int nactiCeleCislo(String vyzva) {
        while (true) {
            try {
                return Integer.parseInt(nactiText(vyzva));
            } catch (NumberFormatException e) {
                System.out.println("Zadejte celé číslo.");
            }
        }
    }
}