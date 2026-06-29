package hr.javalts;

import hr.javalts.java21.KemDemo;
import hr.javalts.java21.PatternMatchingDemo;
import hr.javalts.java21.SequencedCollectionsDemo;
import hr.javalts.java21.VirtualThreadsDemo;
import hr.javalts.java25.FlexibleConstructorDemo;
import hr.javalts.java25.InstanceMainDemo;
import hr.javalts.java25.KdfDemo;
import hr.javalts.java25.ModuleImportDemo;
import hr.javalts.java25.PemDemo;
import hr.javalts.java25.ScopedValuesDemo;
import hr.javalts.java25.StructuredConcurrencyDemo;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Glavni izbornik za sve demo primjere iz prezentacije
 * "Java LTS evolucija 17 → 21 → 25".
 * <p>
 * Pokretanje svih primjera:   mvn -q compile exec:exec
 * Pokretanje pojedinog:       svaki *Demo razred ima vlastiti main()
 *                             (zelena strelica u IntelliJ-u).
 */
public final class Glavna {

    @FunctionalInterface
    interface Demo { void izvedi() throws Exception; }

    public static void main(String[] args) {
        // Redoslijed prati tijek prezentacije (Java 21 → Java 25)
        Map<String, Map.Entry<String, Demo>> izbornik = new LinkedHashMap<>();
        izbornik.put("1",  Map.entry("Java 21 · Virtual Threads (JEP 444)",                 VirtualThreadsDemo::run));
        izbornik.put("2",  Map.entry("Java 21 · Pattern Matching + Record Patterns (441/440)", PatternMatchingDemo::run));
        izbornik.put("3",  Map.entry("Java 21 · Sequenced Collections (JEP 431)",            SequencedCollectionsDemo::run));
        izbornik.put("4",  Map.entry("Java 21 · KEM API + ML-KEM (JEP 452)",                 KemDemo::run));
        izbornik.put("5",  Map.entry("Java 25 · Module Import Declarations (JEP 511)",       ModuleImportDemo::run));
        izbornik.put("6",  Map.entry("Java 25 · Instance main() (JEP 512)",                  InstanceMainDemo::run));
        izbornik.put("7",  Map.entry("Java 25 · Flexible Constructor Bodies (JEP 513)",      FlexibleConstructorDemo::run));
        izbornik.put("8",  Map.entry("Java 25 · Scoped Values (JEP 506)",                    ScopedValuesDemo::run));
        izbornik.put("9",  Map.entry("Java 25 · Structured Concurrency (JEP 505, preview)",  StructuredConcurrencyDemo::run));
        izbornik.put("10", Map.entry("Java 25 · Key Derivation Function API (JEP 510)",      KdfDemo::run));
        izbornik.put("11", Map.entry("Java 25 · PEM Encodings (JEP 470, preview)",           PemDemo::run));

        // Bez interaktivne konzole (npr. CI) ili uz argument "all" → pokreni sve
        boolean interaktivno = System.console() != null && args.length == 0;
        if (!interaktivno) {
            pokreniSve(izbornik);
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                ispisiIzbornik(izbornik);
                System.out.print("Odabir (broj, 0 = sve, q = izlaz): ");
                String odabir = scanner.hasNextLine() ? scanner.nextLine().trim() : "q";

                if (odabir.equalsIgnoreCase("q")) {
                    System.out.println("Doviđenja!");
                    return;
                }
                if (odabir.equals("0")) {
                    pokreniSve(izbornik);
                    continue;
                }
                var stavka = izbornik.get(odabir);
                if (stavka == null) {
                    System.out.println(">> Nepoznat odabir: " + odabir + "\n");
                    continue;
                }
                System.out.println();
                izvedi(stavka);
            }
        }
    }

    private static void ispisiIzbornik(Map<String, Map.Entry<String, Demo>> izbornik) {
        System.out.println("============================================================");
        System.out.println("  Java LTS demo — primjeri iz prezentacije (17 → 21 → 25)");
        System.out.println("============================================================");
        izbornik.forEach((kljuc, vrijednost) ->
                System.out.printf("  %-3s %s%n", kljuc + ".", vrijednost.getKey()));
        System.out.println("------------------------------------------------------------");
    }

    private static void pokreniSve(Map<String, Map.Entry<String, Demo>> izbornik) {
        System.out.println("\n>>> Pokrećem sve primjere redom <<<\n");
        izbornik.values().forEach(Glavna::izvedi);
        System.out.println(">>> Gotovo. <<<");
    }

    private static void izvedi(Map.Entry<String, Demo> stavka) {
        try {
            stavka.getValue().izvedi();
        } catch (Exception e) {
            System.out.println("  [GREŠKA u '" + stavka.getKey() + "']: " + e);
        }
    }
}
