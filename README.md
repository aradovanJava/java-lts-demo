# Java LTS demo — primjeri iz prezentacije (17 → 21 → 25)

Runnable Maven projekt s primjerima **novih funkcionalnosti Jave 21 i Jave 25**
u odnosu na **Javu 17**. Prati istoimenu prezentaciju.

Svaki primjer je samostalna klasa s vlastitom `main()` metodom (može se pokrenuti
zasebno u IntelliJ-u zelenom strelicom), a `hr.javalts.Glavna` nudi izbornik koji
pokreće sve primjere redom.

---

## Preduvjeti

| Alat | Verzija |
|------|---------|
| **JDK** | **25** (LTS) — npr. Eclipse Temurin 25, Oracle JDK 25, OpenJDK 25 |
| Maven | 3.9+ (ili koristi IntelliJ ugrađeni Maven) |

> Projekt koristi i **preview** značajke (Structured Concurrency / JEP 505 i
> PEM Encodings / JEP 470), pa se kompajlira i pokreće uz `--enable-preview`.
> To je već podešeno u `pom.xml`.

---

## Pokretanje iz IntelliJ IDEA

1. **File → Open** i odaberi mapu projekta (ili `pom.xml`).
2. **File → Project Structure → Project**:
   - *SDK*: **25**
   - *Language level*: **25 (Preview) – Compact source files, instance main…**
3. Pokreni `hr.javalts.Glavna` (izbornik) **ili** bilo koji pojedinačni `*Demo`.

Ako IntelliJ prijavi da preview značajke nisu omogućene, provjeri da je language
level postavljen na *„25 (Preview)“* (korak 2).

---

## Pokretanje iz komandne linije (Maven)

```bash
# Kompajliraj
mvn compile

# Pokreni izbornik / sve primjere (prosljeđuje --enable-preview JVM-u)
mvn -q compile exec:exec
```

## Pokretanje bez Mavena (čisti javac/java)

```bash
# Kompajliraj sve
javac --release 25 --enable-preview -encoding UTF-8 \
      -d target/classes $(find src/main/java -name "*.java")

# Pokreni sve primjere
java --enable-preview -cp target/classes hr.javalts.Glavna all
```

## Compact source file (JEP 512) — bez kompajliranja

```bash
java samples/Pozdrav.java
```

---

## Sadržaj — primjeri po JEP-u

### Java 21 (rujan 2023.)

| Klasa | Značajka | JEP | Status |
|-------|----------|-----|--------|
| `java21/VirtualThreadsDemo` | Virtual Threads | 444 | finalno |
| `java21/PatternMatchingDemo` | Pattern Matching za `switch` + Record Patterns | 441 / 440 | finalno |
| `java21/SequencedCollectionsDemo` | Sequenced Collections | 431 | finalno |
| `java21/KemDemo` | KEM API (uz ML-KEM / FIPS 203) | 452 | finalno |

### Java 25 (rujan 2025.)

| Klasa | Značajka | JEP | Status |
|-------|----------|-----|--------|
| `java25/ModuleImportDemo` | Module Import Declarations | 511 | finalno |
| `java25/InstanceMainDemo` | Compact Source Files & Instance `main()` | 512 | finalno |
| `java25/FlexibleConstructorDemo` | Flexible Constructor Bodies | 513 | finalno |
| `java25/ScopedValuesDemo` | Scoped Values | 506 | finalno |
| `java25/StructuredConcurrencyDemo` | Structured Concurrency | 505 | **preview** |
| `java25/KdfDemo` | Key Derivation Function API | 510 | finalno |
| `java25/PemDemo` | PEM Encodings of Cryptographic Objects | 470 | **preview** |
| `samples/Pozdrav.java` | Compact source file (source launcher) | 512 | finalno |

---

## Značajke koje su prvenstveno JVM/runtime (zastavice, ne kod)

Ove se ne demonstriraju kodom nego JVM zastavicama — isprobaj ih pri pokretanju:

```bash
# Compact Object Headers (JEP 519) — manji memorijski otisak
java --enable-preview -XX:+UseCompactObjectHeaders -cp target/classes hr.javalts.Glavna all

# Generational ZGC (JEP 439, Java 21) — niskolatentni GC
java --enable-preview -XX:+UseZGC -Xlog:gc -cp target/classes hr.javalts.Glavna all

# Generational Shenandoah (JEP 521, Java 25)
java --enable-preview -XX:+UseShenandoahGC -Xlog:gc -cp target/classes hr.javalts.Glavna all

# AOT cache (JEP 514, Project Leyden) — brži warmup
java -XX:AOTCacheOutput=app.aot --enable-preview -cp target/classes hr.javalts.Glavna all
java -XX:AOTCache=app.aot       --enable-preview -cp target/classes hr.javalts.Glavna all
```

---

## Napomena o produkciji

U pravom produkcijskom projektu **preview** značajke (505, 470) najbolje je
izolirati u zaseban modul kako ostatak koda ne bi morao biti kompajliran s
`--enable-preview`. Ovdje su radi jednostavnosti svi primjeri u jednom modulu.

Sve ostale značajke (444, 441, 440, 431, 452, 511, 512, 513, 506, 510) su
**finalne** u svojim LTS verzijama i spremne za produkciju.
