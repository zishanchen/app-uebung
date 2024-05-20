package app.exercise.adt;
import app.exercise.visualtree.DrawableTreeElement;

public class Knoten<T extends Comparable<T> > implements DrawableTreeElement<T> {
    public Knoten<T> left;
    public Knoten<T> right;
    public T value;

    public Knoten(T value, Knoten<T> left, Knoten<T> right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

    public boolean isRed() {
        return true;
    }

    public Knoten<T> getLeft() {
        return left;
    }

    public Knoten<T> getRight() {
        return right;
    }

    public T getValue() {
        return value;
    }

    public void setLeft(Knoten<T> left) {
        this.left = left;
    }

    public void setRight(Knoten<T> right) {
        this.right = right;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public int numberOfKnoten() {
        int number = 1;
        if(this.left instanceof Knoten<?>) {
            number += this.left.numberOfKnoten();
        }
        if(this.right instanceof Knoten<?>) {
            number += this.right.numberOfKnoten();
        }
        return number;
    }
}