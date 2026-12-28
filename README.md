# Allgemeines Programmierpraktikum: Exercises

**English** | [Deutsch](README.de.md)

My solutions to the exercises of the course **Allgemeines Programmierpraktikum**
(University of Göttingen, summer semester 2024).

## Exercises

| Exercise | Topic | Code |
|---|---|---|
| 01 | Polynomials over GF(2): addition, multiplication, shift, modulo | `PolynomialGF2.java` |
| 02 | Rational numbers using an interface and an abstract class; RPN calculator | `algebra/`, `testing/RationalTesting.java`, `testing/RPN.java` |
| 03 | Generic binary search tree with iterator, comparable fractions, tree visualisation | `adt/`, `algebra/CompRational.java`, `visualtree/`, `testing/BSTreeTester.java` |
| 04 | Swing image viewer with original, grayscale and black-and-white pattern modes | `gui/AppDrawEvent.java` |

Apart from exercise 01, all paths are relative to `src/app/exercise/`.

## Requirements

- JDK 8 or newer
- Apache Ant (optional)
- A graphical display for exercises 03 and 04

`lib/RedBlackTreeDrawer.jar`, used to draw the trees, is included.

## Build

```bash
mkdir -p build
javac -cp "lib/*" -d build $(find src -name "*.java")
```

Or run `ant compile`. `ant` on its own also packages a JAR into `dist/lib/`.

## Run

On Windows, use `;` instead of `:` in the classpath.

**01: Polynomials over GF(2)** (prints x^0 to x^6 modulo x^3 + x + 1)

```bash
javac -d build PolynomialGF2.java
java -cp build PolynomialGF2
```

**02: Rational numbers**

```bash
java -cp build app.exercise.testing.RationalTesting
```

**02: RPN calculator** (reads one line, separated by spaces)

```bash
echo "3 4 + 2 *" | java -cp build app.exercise.testing.RPN
# 14.0
```

**03: Binary search tree** (reads numerator/denominator pairs)

```bash
echo "1 2 1 4 3 4 5 8 7 8" | java -cp "build:lib/*" app.exercise.testing.BSTreeTester
```

This inserts 1/2, 1/4, 3/4, 5/8 and 7/8, and draws the tree in a window.

**04: Image viewer**

```bash
java -cp build app.exercise.gui.AppDrawEvent src/app/exercise/gui/kandinsky.jpg
```
