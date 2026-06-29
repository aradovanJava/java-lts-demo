package hr.javalts.java25;

import javax.crypto.KDF;
import javax.crypto.SecretKey;
import javax.crypto.spec.HKDFParameterSpec;
import java.security.spec.AlgorithmParameterSpec;
import java.util.HexFormat;

/**
 * Java 25 · JEP 510 — Key Derivation Function (KDF) API (FINALNO)
 * <p>
 * Standardni API za izvođenje ključeva iz tajne (initial key material).
 * Ovdje koristimo HKDF (RFC 5869) ugrađen u SunJCE. Iz <i>jedne</i> master tajne
 * sigurno izvodimo više namjenskih ključeva (npr. za enkripciju i za MAC),
 * bez ovisnosti o vanjskim bibliotekama.
 */
public final class KdfDemo {

    public static void run() throws Exception {
        System.out.println("== Java 25 · Key Derivation Function API (JEP 510) ==");

        byte[] masterTajna = "zajednicka-tajna-iz-TLS-handshakea".getBytes();
        byte[] salt        = "nasumicni-salt".getBytes();

        KDF hkdf = KDF.getInstance("HKDF-SHA256");
        var hex = HexFormat.of();

        // Ključ #1 — za enkripciju (AES-256)
        AlgorithmParameterSpec specEnc = HKDFParameterSpec.ofExtract()
                .addIKM(masterTajna)
                .addSalt(salt)
                .thenExpand("enkripcija".getBytes(), 32);
        SecretKey kljucEnc = hkdf.deriveKey("AES", specEnc);

        // Ključ #2 — za MAC (isti master, drugačiji 'info' kontekst → drugačiji ključ)
        AlgorithmParameterSpec specMac = HKDFParameterSpec.ofExtract()
                .addIKM(masterTajna)
                .addSalt(salt)
                .thenExpand("integritet".getBytes(), 32);
        SecretKey kljucMac = hkdf.deriveKey("HmacSHA256", specMac);

        System.out.println("  Master tajna -> 2 namjenska ključa (isti KDF objekt):");
        System.out.println("    AES ključ  : " + hex.formatHex(kljucEnc.getEncoded()));
        System.out.println("    HMAC ključ : " + hex.formatHex(kljucMac.getEncoded()));
        System.out.println("  Ključevi su različiti zbog različitog 'info' konteksta: "
                + !java.util.Arrays.equals(kljucEnc.getEncoded(), kljucMac.getEncoded()));

        // deriveData() — sirovi bajtovi umjesto SecretKey objekta
        byte[] sirovi = hkdf.deriveData(HKDFParameterSpec.ofExtract()
                .addIKM(masterTajna).addSalt(salt).thenExpand("token".getBytes(), 16));
        System.out.println("    16-bajtni token: " + hex.formatHex(sirovi));

        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        run();
    }
}
