// Java 25 · JEP 512 — Compact Source File (FINALNO)
//
// Cijeli program BEZ 'class' deklaracije, BEZ 'public static void main',
// BEZ ijednog import-a. Idealno za prve programe i male skripte.
//
// Pokretanje izravno iz izvornog koda (source launcher), bez kompajliranja:
//     java samples/Pozdrav.java
//
// (Instance main je finalna značajka pa --enable-preview ovdje NIJE potreban.)

void main() {
    IO.println("Pozdrav, svijete! 👋");
    IO.println("Ovo je compact source file iz Jave 25 (JEP 512).");

    var jezici = java.util.List.of("Java", "Kotlin", "Scala");
    for (var jezik : jezici) {
        IO.println(" - " + jezik);
    }
}
