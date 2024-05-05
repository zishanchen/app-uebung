package app.exercise.algebra;
/**
 * Interface 
 */

public interface Fractional {
    /** 
     * get numerator
     * @return numerator
     */ 
    long getN();
    /**
     * get denominator
     * @return denominator 
     */ 
    long getD();
    /**
     * add operand to object
     * @param operand Fractional-Objekt
     */
    void add(Fractional operand);
    /**
     * subtract operand from object
     * @param operand Fractional-Objekt
     */
    void sub(Fractional operand);
    /**
     * multiply object by operand
     * @param operand Fractional-Objekt
     */
    void mul(Fractional operand);  
    /**
     * divide object by operand
     * @param operand Fractional-Objekt
     */
    void div(Fractional operand);
    /**
     * new additive inverse object
     * @param operand Fractional-Objekt
     * @return negativiertes Fractional-Objekt
     */
    Fractional negation ();
    /**
     * new multiplicative inverse object
     * @param operand Fractional-Objekt
     * @return reziprokes Fractional-Objekt
     */
    Fractional reciprocal ();
}
