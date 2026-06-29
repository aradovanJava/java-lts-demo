package hr.javalts.java25;

/**
 * Java 25 · JEP 513 — Flexible Constructor Bodies (FINALNO)
 * <p>
 * Naredbe (npr. validacija ili priprema argumenata) sada smiju stajati
 * <b>prije</b> poziva {@code super(...)} ili {@code this(...)}, sve dok ne
 * referenciraju objekt koji se tek konstruira. Time nestaju nezgrapni
 * statički pomoćni "trikovi" iz Jave 17.
 */
public final class FlexibleConstructorDemo {

    static class Entitet {
        final int razina;
        Entitet(int razina) {
            this.razina = razina;
        }
    }

    static final class Igrac extends Entitet {
        final String ime;

        Igrac(String ime, int razina) {
            // JEP 513: validacija PRIJE super(...) — u Javi 17 nije bilo dozvoljeno
            if (razina < 1) {
                throw new IllegalArgumentException("Razina mora biti >= 1, dobiveno: " + razina);
            }
            if (ime == null || ime.isBlank()) {
                throw new IllegalArgumentException("Ime ne smije biti prazno");
            }
            // Možemo i pripremiti/normalizirati vrijednost prije super-poziva
            String normalizirano = ime.strip();

            super(razina);              // poziv super-konstruktora više ne mora biti prva naredba
            this.ime = normalizirano;
        }
    }

    public static void run() {
        System.out.println("== Java 25 · Flexible Constructor Bodies (JEP 513) ==");

        Igrac ok = new Igrac("  Duke  ", 7);
        System.out.println("  Kreiran igrač: ime='" + ok.ime + "', razina=" + ok.razina);

        try {
            new Igrac("Loš", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("  Validacija prije super() uhvatila grešku: " + e.getMessage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
