package hr.javalts.java25;

// JEP 511 — Module Import Declarations (FINALNO u Javi 25)
// Jednom linijom uvozimo SVE pakete koje izvozi modul java.base,
// pa ne trebamo zasebne import-e za List, Map, Stream, Collectors, IntStream...
import module java.base;

/**
 * Java 25 · JEP 511 — Module Import Declarations (FINALNO)
 * <p>
 * {@code import module java.base;} zamjenjuje dugačku listu pojedinačnih
 * {@code import java.util.*; import java.util.stream.*; ...} izjava.
 * Posebno korisno za skripte i utility klase koje intenzivno koriste
 * standardnu biblioteku.
 */
public final class ModuleImportDemo {

    public static void run() {
        System.out.println("== Java 25 · Module Import Declarations (JEP 511) ==");

        // List, Stream, Collectors, Map — svi dolaze iz 'import module java.base'
        List<String> igre = List.of("League of Legends", "Counter-Strike 2",
                "Valorant", "Fortnite", "Minecraft");

        Map<Integer, List<String>> poDuljiniImena = igre.stream()
                .collect(Collectors.groupingBy(String::length));

        String najduza = igre.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("-");

        IntStream.rangeClosed(1, 3)
                .forEach(i -> System.out.println("  Runda " + i + " spremna"));

        System.out.println("  Grupe po duljini imena: " + poDuljiniImena);
        System.out.println("  Najduži naziv: " + najduza);
        System.out.println("  (Nije bilo potrebno nijedno pojedinačno 'import java.util...')");
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
