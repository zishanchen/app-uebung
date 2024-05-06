package app.exercise.testing;

import app.exercise.algebra.*;

public class RationalTesting {
    public static void addTest(Rational a, Rational b) {
        Fractional addtest = a.clone();
        addtest.add(b);
        System.out.println(a.toString() + " + " + b.toString() + " = " + addtest.toString());
    }
    public static void subTest(Rational a, Rational b) {
        Fractional subtest = a.clone();
        subtest.sub(b);
        System.out.println(a.toString() + " - " + b.toString() + " = " + subtest.toString());
    }
    public static void mulTest(Rational a, Rational b) {
        Fractional multest = a.clone();
        multest.mul(b);
        System.out.println(a.toString() + " * " + b.toString() + " = " + multest.toString());
    }
    public static void divTest(Rational a, Rational b) {
        Fractional divtest = a.clone();
        divtest.div(b);
        System.out.println(a.toString() + " / " + b.toString() + " = " + divtest.toString());
    }
    public static void negationTest(Rational a) {
        Fractional netest = a.negation();
        System.out.println(a.toString() + " - Negation: " + netest.toString());
    }
    public static void reciprocalTest(Rational a) {
        Fractional retest = a.reciprocal();
        System.out.println(a.toString() + " - Reciprocal: " + retest.toString());
    }
    public static void hashTest(Rational a) {
        System.out.println(a.toString() + " - hashCode: " + a.hashCode());
    }
    public static void equalTest(Rational a, Rational b) {
        System.out.println(a.toString() + " equals to " + b.toString() + "?: " + a.equals(b));
    }
    public static void setterTest(Rational a) {
        Rational setest = a.clone();
        setest.setND(1,10);
        System.out.println("1/10 wird fuer Rational gesetzt: "+ setest.toString());
    }
    public static void getterTest(Rational a) {
        System.out.println(a.toString() + " - numerator: " + a.getN() + "; " + a.toString() + " - denominator: " + a.getD());
    }
    public static void main (String [] args) {
        Rational a = new Rational (3, 4);
        Rational b = new Rational (1, 3);
        Rational c = new Rational (9, 12);
        addTest(a, b);
        subTest(a, b);
        mulTest(a, b);
        divTest(a, b);
        negationTest(a);
        reciprocalTest(a);
        hashTest(a);
        equalTest(a, b);
        equalTest(a, c);
        setterTest(a);
        getterTest(a);
    }
}