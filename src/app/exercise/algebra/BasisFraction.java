package app.exercise.algebra;

/**
 * Abstrakte Klasse zur Implementierung der Methoden add, sub, mul, div, negation und reciprocal <br>
 * @Author Zishan Chen - 05.2024 <br>
 * Universitaet Goettingen <br>
 * @Version 0.1f
 */
public abstract class BasisFraction implements Fractional {
    
    /**
     * Methode zum Setzen von Zaehler und Nenner
     * @param numerator long
     * @param denominator long
     */
    protected abstract void setND (long numerator, long denominator);

    /**
     * Addition-Methode
     * @param operand Fractional-Objekt
     */
    public void add(Fractional operand) {
        setND(getN()*operand.getD()+getD()*operand.getN(), getD()*operand.getD());
    }

    /**
     * Subtraktion-Methode: Substraktion ist Addition mit der Negation
     * @param operand Fractional-Objekt
     */
    public void sub(Fractional operand) {
        add(operand.negation());
    }

    /**
     * Multiplikation-Methode
     * @param operand Fractional-Objekt
     */
    public void mul(Fractional operand) {
        setND(getN()*operand.getN(), getD()*operand.getD());
    }

    /**
     * Division-Methode: Division ist Multiplikation mit der Reciprocal
     * @param operand Fractional-Objekt
     */
    public void div(Fractional operand) {
        mul(operand.reciprocal());
    }
}