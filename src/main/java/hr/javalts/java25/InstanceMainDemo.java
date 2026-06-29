package hr.javalts.java25;

/**
 * Java 25 · JEP 512 — Compact Source Files & Instance Main Methods (FINALNO)
 * <p>
 * Više ne treba {@code public static void main(String[] args)} — dovoljna je
 * <b>instancna</b> metoda {@code void main()}. Uz {@link java.lang.IO} (također
 * iz JEP-a 512) dobivamo {@code IO.println} / {@code IO.readln} bez importa.
 * <p>
 * Najjednostavniji oblik (compact source file, bez {@code class} deklaracije)
 * nalazi se u {@code samples/Pozdrav.java} i pokreće se izravno:
 * <pre>{@code   java samples/Pozdrav.java}</pre>
 */
public class InstanceMainDemo {

    private final String predmet = "Napredne značajke Jave";

    // JEP 512: instancni main — nema 'static', nema 'String[] args'.
    // IntelliJ ga može pokrenuti zelenom strelicom kao ulaznu točku.
    void main() {
        IO.println("== Java 25 · Instance main() (JEP 512) ==");
        IO.println("  Ovo je pokrenuto kroz instancnu metodu 'void main()'.");
        IO.println("  Pristup instancnom polju bez statike: " + predmet);
        IO.println("  IO.println dolazi iz java.lang.IO — bez ijednog import-a.");
        IO.println();
    }

    /** Poziva se iz izbornika (Glavna) — kreira instancu i pokreće main(). */
    public static void run() {
        new InstanceMainDemo().main();
    }
}
