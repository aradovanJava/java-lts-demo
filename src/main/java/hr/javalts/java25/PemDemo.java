package hr.javalts.java25;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PEMDecoder;
import java.security.PEMEncoder;
import java.security.PublicKey;

/**
 * Java 25 · JEP 470 — PEM Encodings of Cryptographic Objects (PREVIEW — treba --enable-preview)
 * <p>
 * Standardni API za čitanje/pisanje kriptografskih objekata (ključevi,
 * certifikati, CRL-ovi) u raširenom PEM formatu (Base64 omotan -----BEGIN...-----).
 * Prije se to radilo ručnim Base64 + DER lijepljenjem.
 */
public final class PemDemo {

    public static void run() throws Exception {
        System.out.println("== Java 25 · PEM Encodings (JEP 470, PREVIEW) ==");

        // Generiraj EC par ključeva
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
        kpg.initialize(256);
        KeyPair par = kpg.generateKeyPair();

        // Kodiraj javni ključ u PEM tekst
        PEMEncoder enkoder = PEMEncoder.of();
        String pem = enkoder.encodeToString(par.getPublic());

        System.out.println("  Javni ključ u PEM formatu:");
        pem.lines().forEach(linija -> System.out.println("    " + linija));

        // Dekodiraj natrag iz PEM teksta u PublicKey
        PEMDecoder dekoder = PEMDecoder.of();
        PublicKey natrag = dekoder.decode(pem, PublicKey.class);

        boolean isti = java.util.Arrays.equals(
                par.getPublic().getEncoded(), natrag.getEncoded());
        System.out.println("  Round-trip (PEM -> objekt -> PEM) uspješan? " + isti);
        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        run();
    }
}
