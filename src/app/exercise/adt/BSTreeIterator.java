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
        Knoten<T> current = source.root;
        currentPosition.push(source.root);
        while(current.getLeft() != null) {
            current = current.getLeft();
            currentPosition.push(current);
        }
    }

    @Override
    public T next() {
        if(currentPosition.isEmpty()) {throw new NoSuchElementException();}
        if(lastRetured == null) {
            lastRetured = currentPosition.peek();
            if(lastRetured.getRight() == null) {
                return currentPosition.pop().getValue();
            }
            return lastRetured.getValue();
        }
        Knoten<T> cPos = currentPosition.peek();
        if(lastRetured == cPos.getLeft()) {
            lastRetured = cPos;
            if(cPos.getRight() == null) {
                currentPosition.pop();
            }
            return cPos.getValue();
        }
        if(lastRetured == cPos) {
            Knoten<T> current = cPos.getRight();
            while(true) {
                currentPosition.push(current);
                if(current.getRight() == null) break;
                current = current.getLeft();
            }
            lastRetured = current;
            if(current.getRight() == null) currentPosition.pop();
            return current.getValue();
        }
        lastRetured = cPos;
        currentPosition.pop();
        return next();
    }

    @Override
    public boolean hasNext() {
        if(currentPosition.isEmpty()) {return false;}
        Knoten<T> cPos = currentPosition.peek();
        if(lastRetured == null || lastRetured != cPos.getRight()) return true;
        Stack<Knoten<T>> trace = (Stack<Knoten<T>>)currentPosition.clone();
        trace.pop();
        Knoten<T> lastChecked = cPos;
        while(true) {
            if(trace.isEmpty()) return false;
            if(trace.peek().getRight() != lastChecked) return true;
            lastChecked = trace.pop();
        }
    }

    @Override
    public void remove() {
        if(source == null) return;
        boolean result = source.remove(lastRetured.getValue());
    }
}