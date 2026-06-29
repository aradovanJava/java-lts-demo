package hr.javalts.java25;

import java.time.Duration;
import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Subtask;

/**
 * Java 25 · JEP 505 — Structured Concurrency (PREVIEW — treba --enable-preview)
 * <p>
 * Skup povezanih zadataka tretira se kao jedna cjelina: zajednički start,
 * čekanje ({@code join}) te automatsko otkazivanje i propagacija grešaka.
 * Svaki podzadatak izvodi se u zasebnoj virtualnoj niti.
 * <p>
 * NAPOMENA: u JDK 25 API je preuređen (JEP 505) — {@code StructuredTaskScope}
 * se otvara statičkom tvorničkom metodom {@code open()} umjesto konstruktorom.
 */
public final class StructuredConcurrencyDemo {

    record Stranica(String korisnik, String narudzbe) {}

    public static void run() throws InterruptedException {
        System.out.println("== Java 25 · Structured Concurrency (JEP 505, PREVIEW) ==");

        uspjesanScenarij();
        scenarijSGreskom();

        System.out.println();
    }

    /** Oba podzadatka uspiju — join() vraća rezultat, pokupimo ga preko Subtask.get(). */
    private static void uspjesanScenarij() throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            Subtask<String> korisnik  = scope.fork(() -> dohvati("korisnik", 120));
            Subtask<String> narudzbe  = scope.fork(() -> dohvati("narudžbe", 80));

            scope.join();   // čeka oba; baca iznimku ako bilo koji padne

            var stranica = new Stranica(korisnik.get(), narudzbe.get());
            System.out.println("  Uspjeh: " + stranica);
        }
    }

    /** Jedan podzadatak baca iznimku → cijeli scope se otkazuje, join() baca FailedException. */
    private static void scenarijSGreskom() throws InterruptedException {
        try (var scope = StructuredTaskScope.open()) {
            scope.fork(() -> dohvati("profil", 60));
            scope.fork(() -> {
                Thread.sleep(Duration.ofMillis(30));
                throw new RuntimeException("servis nedostupan");
            });

            scope.join();
            System.out.println("  (ovo se neće ispisati)");
        } catch (StructuredTaskScope.FailedException e) {
            System.out.println("  Greška u jednom podzadatku otkazala sve: " + e.getCause().getMessage());
        }
    }

    private static String dohvati(String sto, long ms) throws InterruptedException {
        Thread.sleep(Duration.ofMillis(ms));  // simulacija mrežnog poziva
        return "[" + sto + " @ " + Thread.currentThread() + "]";
    }

    public static void main(String[] args) throws InterruptedException {
        run();
    }
}
