 
# Evidence pojištěných

Jednoduchá konzolová aplikace v Javě pro správu pojištěných osob.
Po spuštění nabídne textové menu, přes které lze přidávat pojištěné,
zobrazovat celý seznam a vyhledávat podle jména a příjmení.

## Co aplikace obsahuje

- přidání nového pojištěnce,
- zadání jména, příjmení, věku a telefonního čísla,
- kontrolu povinných textových polí a věku,
- výpis všech uložených pojištěných,
- vyhledání pojištěného podle jména a příjmení bez ohledu na velikost písmen,
- textové menu a opakované použití až do volby ukončení.

Data se ukládají pouze do paměti programu. Po ukončení aplikace jsou tedy
ztracena.

## Jak aplikace funguje

1. Třída `Main` vytvoří instanci evidence a spustí konzolové rozhraní.
2. `EvidenceAplikace` zobrazí menu a zpracuje uživatelský výběr.
3. Při přidání pojištěnce načte vstupy a vytvoří objekt `Pojistenec`.
4. `EvidencePojistencu` uloží pojištěnce do seznamu a umožní jeho výpis
   nebo vyhledání.
5. Výsledky se převádějí na text pomocí metody `toString()` třídy
   `Pojistenec`.

### Příklad menu

```text
1 - Přidat nového pojištěnce
2 - Vypsat všechny pojištěné
3 - Vyhledat pojištěného
4 - Konec
```

Zápis pojištěnce má tento formát:

```text
Jan Novák, 35 let, tel.: 777 123 456
```

## Ověření vstupů

- Jméno ani příjmení nesmí být prázdné.
- Věk musí být celé číslo od 1 do 120 let.
- Telefonní číslo je volitelné; prázdná hodnota se převede na prázdný text.
- Neplatné číselné zadání vyvolá upozornění a program požádá o nový vstup.
- Vyhledávání porovnává jméno i příjmení bez ohledu na velikost písmen.

## Technologie

- Java
- Maven
- konzolové rozhraní
- bez externích závislostí

Projekt má nakonfigurovaný zdrojový a cílový JDK 26 v souboru `pom.xml`.

## Struktura projektu

```text
src/main/java/cz/itnetwork/
├── Main.java                 - vstupní bod aplikace
├── EvidenceAplikace.java     - textové uživatelské rozhraní a menu
├── EvidencePojistencu.java   - ukládání a vyhledávání pojištěných
└── Pojistenec.java           - model pojištěnce a kontrola jeho údajů
```

## Spuštění projektu

Požadované jsou JDK a Maven.

### IntelliJ IDEA

1. Otevřete složku projektu.
2. Nastavte JDK odpovídající konfiguraci projektu.
3. Spusťte metodu `main` ve třídě `cz.itnetwork.Main`.

### Příkazová řádka

Sestavení projektu:

```powershell
mvn compile
```

Spuštění aplikace:

```powershell
java -cp target/classes cz.itnetwork.Main
```
