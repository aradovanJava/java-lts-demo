package hr.javalts.java21;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/**
 * Java 21 · JEP 444 — Virtual Threads (FINALNO)
 * <p>
 * Lagane niti kojima upravlja JVM (a ne OS). Omogućuju da blokirajući
 * ("blocking") kod skalira na tisuće/milijune istovremenih zadataka,
 * bez async/await složenosti. Isti {@link Thread} API kao i dosad.
 */
public final class VirtualThreadsDemo {

    public static void run() throws InterruptedException {
        System.out.println("== Java 21 · Virtual Threads (JEP 444) ==");

        // Broj zadataka. U produkciji ovo mogu biti milijuni — ovdje 50_000
        // da demo brzo završi. Slobodno povećaj na 1_000_000.
        final int brojZadataka = 50_000;
        var zavrseno = new AtomicInteger();

        long t0 = System.nanoTime();

        // Jedan virtualni thread po zadatku — idiomatski način u Javi 21+
        try (var exec = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, brojZadataka).forEach(i ->
                exec.submit(() -> {
                    try {
                        // Simulacija blokirajućeg I/O-a (npr. poziv baze ili REST API-ja).
                        // Kod platform-niti ovo bi blokiralo skupu OS-nit; virtualna
                        // nit se ovdje "odmota" (unmount) s nositelja (carrier thread).
                        Thread.sleep(Duration.ofMillis(50));
                        zavrseno.incrementAndGet();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                })
            );
        } // try-with-resources čeka da svi zadaci završe (graceful shutdown)

        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.printf("  Pokrenuto %,d zadataka, završeno %,d, za %d ms%n",
                brojZadataka, zavrseno.get(), ms);
        System.out.println("  Da su sve niti bile platform-niti, OS bi se ugušio (~1 MB/nit).");

        // Ručno kreiranje pojedinačne virtualne niti
        Thread vt = Thread.ofVirtual().name("primjer-vt").start(() ->
                System.out.println("  Pozdrav iz niti: " + Thread.currentThread()
                        + " (virtualna? " + Thread.currentThread().isVirtual() + ")"));
        vt.join();

        System.out.println();
    }

    /** Omogućuje pokretanje pojedinačno iz IntelliJ-a (green arrow). */
    public static void main(String[] args) throws InterruptedException {
        run();
    }
}
