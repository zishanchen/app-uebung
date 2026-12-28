package app.exercise.adt;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

public class BSTreeIterator<T extends Comparable<T> > implements Iterator<T> {
    public BSTree<T> source = null;
    public Stack<Knoten<T>> currentPosition = new Stack<Knoten<T>>();
    public Knoten<T> lastRetured = null;

    public BSTreeIterator(BSTree<T> source) {
        this.source = source;
        pushLeftPath(source.root);
    }

    /** Legt den Knoten und alle linken Nachfolger auf den Stack; oben liegt danach der kleinste Wert */
    private void pushLeftPath(Knoten<T> current) {
        while(current != null) {
            currentPosition.push(current);
            current = current.getLeft();
        }
    }

    @Override
    public T next() {
        if(currentPosition.isEmpty()) {throw new NoSuchElementException();}
        lastRetured = currentPosition.pop();
        T value = lastRetured.getValue();
        pushLeftPath(lastRetured.getRight());
        return value;
    }

    @Override
    public boolean hasNext() {
        return !currentPosition.isEmpty();
    }

    @Override
    public void remove() {
        if(lastRetured == null) {throw new IllegalStateException();}
        source.remove(lastRetured.getValue());
        lastRetured = null;
    }
}