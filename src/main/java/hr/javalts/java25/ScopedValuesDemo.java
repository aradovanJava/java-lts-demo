package hr.javalts.java25;

/**
 * Java 25 · JEP 506 — Scoped Values (FINALNO)
 * <p>
 * Nepromjenjiv kontekst vezan uz leksički doseg — sigurnija i jeftinija
 * zamjena za {@link ThreadLocal}, bez curenja memorije u thread-poolovima i
 * virtualnim nitima. Vrijednost je vidljiva samo unutar {@code run(...)} bloka
 * i automatski se "skida" kad blok završi.
 */
public final class ScopedValuesDemo {

    record Korisnik(String ime, String uloga) {}

    // Kontekst koji želimo dijeliti kroz pozive bez provlačenja kroz argumente.
    private static final ScopedValue<Korisnik> TRENUTNI_KORISNIK = ScopedValue.newInstance();

    public static void run() {
        System.out.println("== Java 25 · Scoped Values (JEP 506) ==");

        Korisnik korisnik = new Korisnik("aradovan", "ADMIN");

        // Vrijednost je vezana samo za trajanje ovog run(...) bloka
        ScopedValue.where(TRENUTNI_KORISNIK, korisnik)
                .run(ScopedValuesDemo::obradiZahtjev);

        // Izvan dosega vrijednost više nije vezana
        System.out.println("  Izvan dosega vezan? " + TRENUTNI_KORISNIK.isBound());
        System.out.println();
    }

    private static void obradiZahtjev() {
        // Bilo gdje dublje u lancu poziva čitamo kontekst — bez parametara
        provjeriOvlasti();
        upisiUDnevnik("Brisanje zapisa #42");
    }

    private static void provjeriOvlasti() {
        Korisnik k = TRENUTNI_KORISNIK.get();
        System.out.println("  Provjera ovlasti: " + k.ime() + " ima ulogu " + k.uloga());
    }

    private static void upisiUDnevnik(String akcija) {
        Korisnik k = TRENUTNI_KORISNIK.get();
        System.out.println("  [LOG] " + k.ime() + " -> " + akcija);
    }

    public static void main(String[] args) {
        run();
    }
}
