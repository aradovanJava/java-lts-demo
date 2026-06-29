package hr.javalts.java21;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;

/**
 * Java 21 · JEP 431 — Sequenced Collections (FINALNO)
 * <p>
 * Nova sučelja ({@link SequencedCollection}, {@link SequencedMap}, SequencedSet)
 * s definiranim redoslijedom i jedinstvenim pristupom prvom/zadnjem elementu
 * te obrnutom pogledu — što je prije bilo nekonzistentno po kolekcijama.
 */
public final class SequencedCollectionsDemo {

    public static void run() {
        System.out.println("== Java 21 · Sequenced Collections (JEP 431) ==");

        // ArrayList sada implementira SequencedCollection
        SequencedCollection<String> kolekcija = new ArrayList<>(List.of("berry", "citrus"));

        kolekcija.addFirst("apple");   // prije: nije postojalo jedinstveno
        kolekcija.addLast("date");

        System.out.println("  kolekcija       = " + kolekcija);
        System.out.println("  getFirst()      = " + kolekcija.getFirst());
        System.out.println("  getLast()       = " + kolekcija.getLast());
        System.out.println("  reversed()      = " + kolekcija.reversed());

        // SequencedMap — npr. LinkedHashMap
        SequencedMap<String, Integer> ljestvica = new LinkedHashMap<>();
        ljestvica.put("Ana", 95);
        ljestvica.put("Marko", 88);
        ljestvica.put("Iva", 91);

        System.out.println("  firstEntry()    = " + ljestvica.firstEntry());
        System.out.println("  lastEntry()     = " + ljestvica.lastEntry());
        ljestvica.putFirst("Tonka", 99);
        System.out.println("  nakon putFirst  = " + ljestvica);
        System.out.println("  reversed (map)  = " + ljestvica.reversed());

        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
