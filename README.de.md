# Allgemeines Programmierpraktikum: Übungen

[English](README.md) | **Deutsch**

Meine Lösungen zu den Übungen des Kurses **Allgemeines Programmierpraktikum**
(Universität Göttingen, Sommersemester 2024).

## Übungen

| Übung | Thema | Code |
|---|---|---|
| 01 | Polynome über GF(2): Addition, Multiplikation, Shift, Modulo | `PolynomialGF2.java` |
| 02 | Rationale Zahlen mit Interface und abstrakter Klasse; UPN-Rechner | `algebra/`, `testing/RationalTesting.java`, `testing/RPN.java` |
| 03 | Generischer binärer Suchbaum mit Iterator, vergleichbare Brüche, Baumdarstellung | `adt/`, `algebra/CompRational.java`, `visualtree/`, `testing/BSTreeTester.java` |
| 04 | Swing-Bildanzeige mit Original-, Graustufen- und Schwarz-Weiß-Mustermodus | `gui/AppDrawEvent.java` |

Außer bei Übung 01 sind alle Pfade relativ zu `src/app/exercise/`.

## Voraussetzungen

- JDK 8 oder neuer
- Apache Ant (optional)
- Eine grafische Oberfläche für die Übungen 03 und 04

`lib/RedBlackTreeDrawer.jar` zum Zeichnen der Bäume ist enthalten.

## Kompilieren

```bash
mkdir -p build
javac -cp "lib/*" -d build $(find src -name "*.java")
```

Alternativ `ant compile`. Der Aufruf `ant` ohne Argumente erstellt zusätzlich ein JAR in `dist/lib/`.

## Ausführen

Unter Windows im Classpath `;` statt `:` verwenden.

**01: Polynome über GF(2)** (gibt x^0 bis x^6 modulo x^3 + x + 1 aus)

```bash
javac -d build PolynomialGF2.java
java -cp build PolynomialGF2
```

**02: Rationale Zahlen**

```bash
java -cp build app.exercise.testing.RationalTesting
```

**02: UPN-Rechner** (liest eine Zeile, durch Leerzeichen getrennt)

```bash
echo "3 4 + 2 *" | java -cp build app.exercise.testing.RPN
# 14.0
```

**03: Binärer Suchbaum** (liest Paare aus Zähler und Nenner)

```bash
echo "1 2 1 4 3 4 5 8 7 8" | java -cp "build:lib/*" app.exercise.testing.BSTreeTester
```

Fügt 1/2, 1/4, 3/4, 5/8 und 7/8 ein und zeichnet den Baum in einem Fenster.

**04: Bildanzeige**

```bash
java -cp build app.exercise.gui.AppDrawEvent src/app/exercise/gui/kandinsky.jpg
```
