package app.exercise.algebra;
/**
 * Klasse, die von Rational erbt und java.lang.Comparable<T> implementiert und die Methode compareTo besitzt
 * @Author Zishan Chen 05.24 <br>
 * Universitaet Goettingen <br>
 * @Version 1.0f 
 */
public class CompRational extends Rational implements java.lang.Comparable<CompRational> {
    /**Konstruktur*/
    public CompRational(long n, long d) {
        super(n, d);
    } 
    /**
     * Methode, die die Methode compareTo der Schnittstelle Comparable implementiert
     * @param cr CompRational-Objekt
     * @return 0 wenn gleich; 1 wenn groesser als; -1 wenn kleiner als
     */
    public int compareTo(CompRational cr) {
        if (this.equals(cr)) {return 0;}
        double thiswert = getN()/(double)getD();
        double crwert = cr.getN()/(double)cr.getD();
        if (thiswert > crwert) {return 1;}
        return -1;
    }
} 