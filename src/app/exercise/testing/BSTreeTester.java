package app.exercise.testing;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.InputMismatchException;
import java.util.Iterator;
import app.exercise.adt.BSTree;
import app.exercise.algebra.CompRational;
import app.exercise.visualtree.RedBlackTreeDrawer;

public class BSTreeTester {
    public static void main(String [] args) throws IOException {
        System.out.println("Geben Sie die Zahlen hier ein: ");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String eingabe = "";
        try {
            eingabe = reader.readLine();
        }
        catch(IOException e) {
            throw e;
        }
        String [] number = eingabe.split("\\s+");
        if(number.length % 2 != 0) {
            throw new InputMismatchException("Bitte geben Sie gerade Anzahl ganzer Zahlen ein!");
        }

        CompRational[] rational = new CompRational[number.length / 2];
        for(int i = 0; i < number.length; i += 2) {
            long a = Long.parseLong(number[i]);
            long b = Long.parseLong(number[i+1]);
            rational[i/2] = new CompRational(a, b);
        }

        BSTree<CompRational> first = new BSTree<CompRational>();
        RedBlackTreeDrawer<CompRational> vitree = new RedBlackTreeDrawer<CompRational>();
        vitree.draw(first.root);
        for(int i = 0; i < rational.length; i++) {
            first.add(rational[i]);
            vitree.draw(first.root);
        }
        Object[] content = first.toArray();
        System.out.println("Contents of the first tree: ");
        for(int i = 0; i < rational.length; i++) {
            System.out.println(content[i]);
        }

        System.out.println("Secondary tree: ");
        BSTree<CompRational> second = new BSTree<CompRational>();
        BSTree<CompRational> third = new BSTree<CompRational>();
        for(int i = 0; i < rational.length; i++) {
            if(i%2 == 0) {
                second.add(rational[i]);
            } else {
                third.add(rational[i]);
            }
        }
        System.out.println(second.toString());
        System.out.println(third.toString());

        System.out.println("Iteratortest: ");
        Iterator<CompRational> itsecond = second.iterator();
        Iterator<CompRational> itthird = third.iterator();
        while(itsecond.hasNext()){
            System.out.println(itsecond.next());
        }
        while(itthird.hasNext()) {
            System.out.println(itthird.next());
        }

        System.out.println("Test if contains: ");
        System.out.println(first.containsAll(second));
        System.out.println(first.containsAll(third));
        System.out.println(first.contains(rational[0]));
        System.out.println(first.contains(rational[rational.length-1]));

        System.out.println("Test remove: ");
        first.remove(rational[0]);
        vitree.draw(first.root);
        first.remove(rational[rational.length-1]);
        vitree.draw(first.root);
        CompRational least = rational[0];
        CompRational greatest = rational[rational.length-1];
        for(int i = 0; i < 100; i++) {
            CompRational randomNumber = new CompRational(least.getN(), least.getD());
            randomNumber.add(new CompRational(Math.round(Math.random() * 1000) * greatest.getN() * least.getD() - greatest.getD() * least.getN(), greatest.getD() * least.getD() * 1000));
            if(first.contains(randomNumber)) {
                first.remove(randomNumber);
                vitree.draw(first.root);
            }
        }

    }
}
