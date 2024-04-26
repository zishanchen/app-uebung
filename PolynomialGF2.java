class PolynomialGF2 {
    final int n;
    private boolean [] koe;
    final PolynomialGF2 ZERO = null;
    boolean [] one = {true};
//    final PolynomialGF2 ONE = new PolynomialGF2(one);
    final PolynomialGF2 ONE = null;

/*    PolynomialGF2 (){
        return (PolynomialGF2)ONE;
    }*/

    PolynomialGF2 (boolean[] ko) {
        koe = trim(ko);
        n = ko.length;
        koe = ko;
    }

    private boolean [] trim (boolean[] ko) {
        int len = ko.length;
        if (ko[len-1] == false) {
            boolean [] real = new boolean [len-2];
            for (int i = 0; i < (len-2); i++) {
                real[i] = ko[i];
            }
            return trim(real);
        } else {
            return ko;
        }
    }

    public int [] toArray () {
        int [] ko = new int [n];
        for (int i = 0; i < n; i++) {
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
        }
        return false;
    }

    boolean isOne () {
        if (this.euqals(ONE)) {
            return true;
        }
        return false;
    }

    public PolynomialGF2 clone() {
        PolynomialGF2 neu = new PolynomialGF2(this.koe);
        return neu;
    }

    public boolean euqals (PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        if (lena != lenb) {
            return false;
        } else {
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] != pn.koe[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public String toString() {
        if(this.isZero()) {
            return "null";
        } else if (this.isOne()) {
            return "1";
        } else if (this.koe.length == 2) {
            if (this.koe[0] == false) {
                return "x";
            } else {
                return "x + 1";
            }
        } else {
            String s = "x^"+ this.koe.length;
            for (int i = (this.koe.length-2); i > 1; i--) {
                if (this.koe[i] == true) {
                    s += "+ x^"+i+" ";
                }
            }
            if (this.koe[1] == true) {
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
        for (int i = 0; i < n; i++) {
            wert += val[i]*(int)Math.pow(2, i);
        }
        return wert;

    }

    public PolynomialGF2 addition(PolynomialGF2 pn) {
        int lenpn = pn.koe.length;
        if (n > lenpn) {
            boolean [] neuko = new boolean [n];
            for (int i = 0; i < lenpn; i++) {
                if (this.koe[i] == pn.koe[i]) {
                    neuko[i] = false;
                } else {
                    neuko[i] = true;
                }
            }
            for (int i = lenpn; i < n; i++) {
                neuko[i] = true;
            }
            return new PolynomialGF2 (neuko);
        } else {
            return pn.addition(this);
        }
    }

    public PolynomialGF2 times(PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        boolean [] neu = new boolean [lena+lenb];
        PolynomialGF2 ergebnis = new PolynomialGF2(neu);
        if (lena > lenb) {
            for (int i = 0; i < lena; i++) {
                if (this.koe[i] == true) {
                    ergebnis = ergebnis.addition(pn.shift(i));
                }

            }
            return ergebnis;
        } else {
            return pn.times(this);
        }

    }

    public PolynomialGF2 mod (PolynomialGF2 pn) {
        int lena = this.koe.length;
        int lenb = pn.koe.length;
        if (lena < lenb) {
            return pn;
        } else {
            int diff = lena-lenb;
            boolean [] restakoe = new boolean [lenb-1];
            for (int i = 0; i < lenb-1; i++) {
                restakoe[i] = pn.koe[i];
            }
            PolynomialGF2 restav = new PolynomialGF2(restakoe);
            PolynomialGF2 restan = restav.shift(diff);
            boolean [] restbkoe = new boolean[lena-1];
            for (int i = 0; i < lena-1; i++) {
                restbkoe[i] = this.koe[i];
            }
            PolynomialGF2 restb = new PolynomialGF2(restbkoe);
            PolynomialGF2 rest = restan.addition(restb);
            return rest.mod(pn);
        }

    }

    public int degree (PolynomialGF2 pne, PolynomialGF2 pnz) {
        return this.koe.length;

    } 

    public PolynomialGF2 shift (int k) {
        if (k < 0) {
            return null;
        } else {
            int neulen = this.koe.length+k;
            boolean [] neuko = new boolean [neulen];
            for (int i = 0; i < neulen; i++) {
                if (this.koe[i] == true) {
                    neuko[i+k] = true;
                }
            }
            return new PolynomialGF2(neuko);

        }

    }

    public static void main (String [] args) {
        System.out.println("i\t|\thash\t|x^i");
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
        int anzahl = 7;
        for (int i = 0; i < anzahl; i++) {
            System.out.println(i+" \t");
            System.out.print(test[i].hashCode());
            System.out.print(" \t");
            System.out.print(test[i].mod(p));
        }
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