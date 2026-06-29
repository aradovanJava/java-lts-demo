package hr.javalts.java21;

import javax.crypto.KEM;
import javax.crypto.SecretKey;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.HexFormat;

/**
 * Java 21 · JEP 452 — Key Encapsulation Mechanism (KEM) API (FINALNO)
 * <p>
 * KEM je gradivni blok za post-kvantnu kriptografiju (PQC). Ovdje koristimo
 * <b>ML-KEM</b> (Kyber, FIPS 203) — algoritam ugrađen u JDK od verzije 24/25.
 * <p>
 * Tijek: pošiljatelj enkapsulira tajnu javnim ključem primatelja; primatelj je
 * dekapsulira svojim privatnim ključem. Obje strane dobiju <i>isti</i> tajni ključ,
 * a da on nikad ne putuje mrežom.
 */
public final class KemDemo {

    public static void run() throws Exception {
        System.out.println("== Java 21 · KEM API + ML-KEM (JEP 452 / FIPS 203) ==");

        // 1) Primatelj generira par ključeva (ML-KEM-768)
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("ML-KEM-768");
        KeyPair par = kpg.generateKeyPair();

        KEM kem = KEM.getInstance("ML-KEM");

        // 2) Pošiljatelj: enkapsulacija tajne javnim ključem primatelja
        KEM.Encapsulator enkapsulator = kem.newEncapsulator(par.getPublic());
        KEM.Encapsulated enkapsulirano = enkapsulator.encapsulate();
        SecretKey tajnaPosiljatelja = enkapsulirano.key();
        byte[] sifrat = enkapsulirano.encapsulation(); // ovo ide preko mreže

        // 3) Primatelj: dekapsulacija privatnim ključem
        KEM.Decapsulator dekapsulator = kem.newDecapsulator(par.getPrivate());
        SecretKey tajnaPrimatelja = dekapsulator.decapsulate(sifrat);

        var hex = HexFormat.of();
        System.out.println("  Veličina šifrata (ide mrežom): " + sifrat.length + " B");
        System.out.println("  Tajna (pošiljatelj): " + hex.formatHex(tajnaPosiljatelja.getEncoded()).substring(0, 32) + "...");
        System.out.println("  Tajna (primatelj):   " + hex.formatHex(tajnaPrimatelja.getEncoded()).substring(0, 32) + "...");
        boolean jednake = java.util.Arrays.equals(
                tajnaPosiljatelja.getEncoded(), tajnaPrimatelja.getEncoded());
        System.out.println("  Dijeljena tajna identična na obje strane? " + jednake);

        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        run();
    }
}
