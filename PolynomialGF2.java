class PolynomialGF2 {
    final int n;
    private boolean [] koe;
    final PolynomialGF2 ZERO = null;
//    final PolynomialGF2 ONE = new PolynomialGF2(new boolean [] {true});

/*    PolynomialGF2 (){
        this = ONE;
    } Was soll der Rückgabewert von Default-Konstruktor sein???*/

    PolynomialGF2 (boolean[] ko) {
        koe = ko;
        n = ko.length;
    }

/*    PolynomialGF2 (boolean[] ko) {
        koe = trim(ko);
        n = koe.length;
    } trim-Methode funktioniert nicht */ 

    private boolean [] trim (boolean[] ko) {
        int len = ko.length;
        if (len == 1) {
            if (ko[0] == true) {
                return ko;
            } else {
                return null;
            }
        }
        if (ko[len-1] == false) {       //wenn das letzte Element des Felds false ist
            boolean [] real = new boolean [len-1];      //löschen wir dieses Element bzw, koipieren wir nur die ersten len-1 Elemente
            for (int i = 0; i < (len-1); i++) {
                real[i] = ko[i];
            }
            return trim(real);          //dann prüpfen wir das neue Feld bis das letzte Element nicht false ist
        } else {
            return ko;
        }
    }

    public int [] toArray () {          //boolean to int
        int [] ko = new int [this.koe.length];
        for (int i = 0; i < this.koe.length; i++) {
            if (this.koe[i] == true) {
                ko[i] = 1;
            } else {
                ko[i] = 0;
            }
        }
        return ko;
    }

    boolean isZero () {
        if (this.euqals(ZERO)) {
            return true;
        } else {
            return false;
        }
    }

    boolean isOne () {      //mein Eins-Polynom funktioniert nicht: um einen Komplifehler zu vermeiden, benutze ich hier ZERO
        if (this.euqals(ZERO)) {
            return true;
        } else {
            return false;
        }
    }

    public PolynomialGF2 clone() {
        PolynomialGF2 neu = new PolynomialGF2(this.koe);
        return neu;
    }

    public boolean euqals (PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        if (lena != lenb) {         //Grad ungleich: nicht gleich
            return false;
        } else {
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] != pn.koe[i]) {     //wenn mindesten ein Element ungleich ist, sind sie nicht equals
                    return false;
                }
            }
        }
        return true;
    }

    public String toString() {
        if (this.koe.length == 1) {
            return "1";
        } else if (this.koe.length == 2) {
            if (this.koe[0] == false) {
                return "x";
            } else {
                return "x + 1";
            }
        } else if (this.koe.length == 3) {
            String s = "x^2";
            if (this.koe[1] == true) {
                s += " + x";
            }
            if (this.koe[0] == true) {
                s += " + 1";
            }
            return s;
        } else {
            String s = "x^"+ (this.koe.length-1);       //zuerst x mit höchstem Grad
            for (int i = (this.koe.length-2); i > 1; i--) {
                if (this.koe[i] == true) {
                    s += "+ x^"+i+" ";
                }
            }
            if (this.koe[1] == true) {      //am Ende betrachten wir x und 1 (Schreibweise unterschiedlich)
                s += "+ x";
            }
            if (this.koe[0] == true) {
                s += " + 1";
            }
            return s;
        }
    }

    public int hashCode() {
        int [] val = this.toArray();
        int wert = 0;
        for (int i = 0; i < val.length; i++) {
            wert += val[i]*(int)Math.pow(2, i);     //berechnet nac der Formel im Blatt
        }
        return wert;

    }

    public PolynomialGF2 addition(PolynomialGF2 pn) {
        if (pn == null) {       //wenn mit nichts addieren
            return this;
        }
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        if (lena == lenb) {
            boolean [] neu = new boolean [lena];
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] == pn.koe[i]) {     //XOR-Operation
                    neu[i] = false;
                } else {
                    neu[i] = true;
               }
            }
            return new PolynomialGF2 (neu); 
        } else if (lena > lenb) {
            boolean [] neu = new boolean [lena];
            for (int i = 0; i < lenb; i++) {
                if (this.koe[i] == pn.koe[i]) {
                    neu[i] = false;
                } else {
                    neu[i] = true;
                }
            }
            for (int i = lenb; i < lena; i++) {     //die restlichen Werte: true, da in dem anderen sind sie immer false (kein Wert vorhaden)
                neu[i] = true;
            }
            return new PolynomialGF2 (neu);
        } else {
            boolean [] neu = new boolean [lenb];
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] == pn.koe[i]) {
                    neu[i] = false;
                } else {
                    neu[i] = true;
                }
            }
            for (int i = lena; i < lenb; i++) {
                neu[i] = true;
            }
            return new PolynomialGF2 (neu);            
        }
    }

    public PolynomialGF2 times(PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        boolean [] neu = new boolean [lena+lenb];       //Grad des neuen Polynoms: zum Beispel x^2*x^3 = x^5
        PolynomialGF2 ergebnis = new PolynomialGF2(neu);
        if (lena > lenb) {              //Beispiel: x^2 * (x+1) ({false, false, true} * {true, true})
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] == true) {
                    ergebnis = ergebnis.addition(pn.shift(i));      //{false, false, false, false, false} + {false, true, true}
                }                                                      //(x+1) shift 1 {true, true} --> {false, true, true}
            }
            return ergebnis;                //{false, true, true} (x+x^2)
        } else {
            return pn.times(this);          //otherwise: switch Position
        }

    }

    public PolynomialGF2 mod (PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        if (lena < lenb) {          //zum Beispiel: x mod x^3+x+1 --> x
            return this;
        } else {
            int diff = lena-lenb;       //Beispiel: x^5 mod x^3+x+1, diff = 2------------------x^3+x^2 mod x^3+x+1, diff = 0
            boolean [] restakoe = new boolean [lenb-1];
            for (int i = 0; i < lenb-1; i++) {
                restakoe[i] = pn.koe[i];            //resta: x+1----------------resta: x+1
            }
            PolynomialGF2 restav = new PolynomialGF2(restakoe);     //vor shift: x+1-------shift 0 bleibt unverändert
            PolynomialGF2 restan = restav.shift(diff);              //nach shift: x^3+x^2
            boolean [] restbkoe = new boolean[lena-1];
            for (int i = 0; i < lena-1; i++) {
                restbkoe[i] = this.koe[i];      //restb: null-----------restb: x^2
            }
            PolynomialGF2 restb = new PolynomialGF2(restbkoe);
            PolynomialGF2 rest = restan.addition(restb);    //rest: x^3+x^2---------rest: x^2+x+1
            return rest.mod(pn);        //lena < lenb: return rest bzw. x^2+x+1
        }

    }

    public int degree () {
        return this.koe.length;

    } 

    public PolynomialGF2 shift (int k) {
        if (k < 0) {
            return null;
        } else if (k == 0) {        //shift 0: bleibt unverändert
            return this;
        } else {
            int neulen = this.koe.length+k;
            boolean [] neuko = new boolean [neulen];
            for (int i = 0; i < this.koe.length; i++) {
                if (this.koe[i] == true) {      //wenn i true, i+k true
                    neuko[i+k] = true;
                }
            }
            return new PolynomialGF2(neuko);

        }

    }

    public static void main (String [] args) {
        System.out.println("i\t|hash\t|x^i");
        System.out.println("-------------------------------------");
        boolean [] pkoe = {true, true, false, true};
        PolynomialGF2 p = new PolynomialGF2 (pkoe);
        boolean [] zerokoe = {true};
        PolynomialGF2 zero = new PolynomialGF2 (zerokoe);
        boolean [] einskoe = {false, true};
        PolynomialGF2 eins = new PolynomialGF2 (einskoe);
        boolean [] zweikoe = {false, false, true};
        PolynomialGF2 zwei = new PolynomialGF2 (zweikoe);
        boolean [] dreikoe = {false, false, false, true};
        PolynomialGF2 drei = new PolynomialGF2 (dreikoe);
        boolean [] vierkoe = {false, false, false, false, true};
        PolynomialGF2 vier = new PolynomialGF2 (vierkoe);
        boolean [] fuenfkoe = {false, false, false, false, false, true};
        PolynomialGF2 fuenf = new PolynomialGF2 (fuenfkoe);
        boolean [] sechskoe = {false, false, false, false, false, false, true};
        PolynomialGF2 sechs = new PolynomialGF2 (sechskoe);
        PolynomialGF2 [] test =  {zero, eins, zwei, drei, vier, fuenf, sechs};
        System.out.print("0\t|");
        System.out.print(zero.mod(p).hashCode()+"\t|");
        System.out.print(zero.mod(p));
        System.out.println();
        System.out.print("1\t|");
        System.out.print(eins.mod(p).hashCode()+"\t|");
        System.out.print(eins.mod(p));
        System.out.println();
        System.out.print("2\t|");
        System.out.print(zwei.mod(p).hashCode()+"\t|");
        System.out.print(zwei.mod(p));
        System.out.println();
        System.out.print("3\t|");
        System.out.print(drei.mod(p).hashCode()+"\t|");
        System.out.print(drei.mod(p));
        System.out.println();
        System.out.print("4\t|");
        System.out.print(vier.mod(p).hashCode()+"\t|");
        System.out.print(vier.mod(p));
        System.out.println();
        System.out.print("5\t|");
        System.out.print(fuenf.mod(p).hashCode()+"\t|");
        System.out.print(fuenf.mod(p));
        System.out.println();
        System.out.print("6\t|");
        System.out.print(sechs.mod(p).hashCode()+"\t|");
        System.out.print(sechs.mod(p));
        System.out.println();
    }
}
/*    public static void main (String [] args) {
        int anzahl = Integer.parseInt(args[0]);
        System.out.println("i\t|\thash\tx^i");
        System.out.println("-------------------------------------");
        boolean [] pkoe = {true, true, false, true};
        PolynomialGF2 p = new PolynomialGF2 (pkoe);
        for (int i = 0; i < anzahl; i++) {
            boolean [] gfkoe = new boolean [i+1];
            for (int j = 0; j < anzahl; j++) {
                gfkoe[j] = true;
            }
            PolynomialGF2 gf = new PolynomialGF2(gfkoe);
            System.out.println(i+" \t");
            System.out.print(gf.hashCode());
            System.out.print(" \t");
            System.out.print(gf.mod(p));
            System.out.println();
        }

    } */