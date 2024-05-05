package app.exercise.algebra;
/**
 * Klasse, die von der Klasse BasisFraction erbt <br>
 * @Author Zishan Chen 05.2024 <br>
 * Universitaet Goettingen <br>
 * @Version 1.0f
 */
public class Rational extends BasisFraction {
    /** numerator */
    private long N;
    /**denominator */
    private long D;
    /**Konstruktor zur Initialisierung*/
    public Rational(long n, long d) {
        setND(n, d);
    }

    /**
     * Methode zum Setzen von Zaehler und Nenner mit der Anwendung vom Euklidischen Algorithmus, damit der Zaehler und der Nenner teilerfremd sind
     * Nenner soll immer positiv sein: wenn Nenner negativ ist, wrd Zaehler negatiert und Nenner positiv gesetzt
     * @param n long
     * @param d long
     */
    public void setND(long n, long d) {
        long ggt = Rational.gcd(n, d);
        long N = n/ggt;
        long D = d/ggt;
        if (D < 0) {
            D = -D;
            N = -N;
        }
    }
    /**
     * Mit dem Euklidischen Algorithmus berechnet diese Methode den groessten gemeinsamer Teiler von numerator und deminator
     * @param n long
     * @param d long
     * @return ggt der groesste gemeinsamer Teiler von n und d
     */
    public static long gcd (long n, long d) {
        if (d == 0) {return n;}
        return gcd(d, n%d);
    }

    public long getN() {
        return N;
    }

    public long getD() {
        return D;
    }
    public Fractional negation() {
        return new Rational(-getN(), -getD());
    }
    public Fractional reciprocal() {
        return new Rational(getD(), getN());
    }
    public Fractional clone() {
        return new Rational(getN(), getD());
    }

    public String toString() {
        if (getD() == 1) {return "1";}
        return (Long.toString(getN()) + "/" + Long.toString(getD()));
    }

    public boolean equals(Fractional f) {
        if (getN()/(double)getD() == f.getN() /(double)f.getD()) {return true;}
        return false;
    }

    public int hashCode() {
        double wert = getN() / (double)getD();
        int hashWert = Double.hashCode(wert);
        return hashWert;
    }




}