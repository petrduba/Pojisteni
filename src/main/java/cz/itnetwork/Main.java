package cz.itnetwork;

public class Main {
    // Spustí aplikaci a předá jí novou instanci evidence.
    public static void main(String[] args) {
        new EvidenceAplikace(new EvidencePojistencu()).spust();
    }
}
