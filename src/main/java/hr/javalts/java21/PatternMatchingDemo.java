package hr.javalts.java21;

/**
 * Java 21 · JEP 441 (Pattern Matching for switch) + JEP 440 (Record Patterns) — FINALNO
 * <p>
 * "Data-oriented programming": grananje po tipu, dekompozicija recorda,
 * {@code when} guard uvjeti i obavezna iscrpnost (exhaustiveness) — bez ručnog
 * castanja i bez {@code instanceof} ljestvice kao u Javi 17.
 */
public final class PatternMatchingDemo {

    // Zatvorena (sealed) hijerarhija — kompajler zna sve dozvoljene podtipove.
    sealed interface Oblik permits Krug, Pravokutnik, Trokut {}

    record Krug(double polumjer) implements Oblik {}
    record Pravokutnik(double sirina, double visina) implements Oblik {}
    record Trokut(double osnovica, double visina) implements Oblik {}

    /** Java 17 stil — ručna instanceof ljestvica (radi referencu). */
    static String opisJava17(Object o) {
        if (o instanceof Krug k) {
            return "krug r=" + k.polumjer();
        } else if (o instanceof Pravokutnik p) {
            return "pravokutnik " + p.sirina() + "x" + p.visina();
        }
        return "nepoznato";
    }

    /** Java 21 stil — switch + record patterns + guard (when) + exhaustiveness. */
    static String klasificiraj(Oblik oblik) {
        return switch (oblik) {
            case Krug(double r) when r > 100      -> "ogroman krug (r=" + r + ")";
            case Krug(double r)                   -> "krug (r=" + r + ")";
            case Pravokutnik(double s, double v)
                    when s == v                   -> "kvadrat (" + s + ")";
            case Pravokutnik(double s, double v)  -> "pravokutnik (" + s + "x" + v + ")";
            case Trokut(double o, double v)       -> "trokut (P=" + (o * v / 2) + ")";
            // Nema 'default' — kompajler garantira da su svi slučajevi pokriveni.
        };
    }

    static double povrsina(Oblik oblik) {
        return switch (oblik) {
            case Krug(double r)                  -> Math.PI * r * r;
            case Pravokutnik(double s, double v) -> s * v;
            case Trokut(double o, double v)      -> o * v / 2;
        };
    }

    public static void run() {
        System.out.println("== Java 21 · Pattern Matching za switch + Record Patterns (JEP 441/440) ==");

        Oblik[] oblici = {
                new Krug(5),
                new Krug(150),
                new Pravokutnik(4, 4),
                new Pravokutnik(3, 6),
                new Trokut(6, 8)
        };

        for (Oblik o : oblici) {
            System.out.printf("  %-32s | površina = %.2f%n", klasificiraj(o), povrsina(o));
        }

        System.out.println("  (Java 17 usporedba: " + opisJava17(new Krug(5)) + ")");
        System.out.println();
    }

    public static void main(String[] args) {
        run();
    }
}
