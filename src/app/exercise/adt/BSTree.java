package app.exercise.adt;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

public class BSTree<T extends Comparable<T>> extends AbstractCollection {
    
    public Knoten<T> root = null;

    public BSTree() {

    }

    public BSTree(T value) {
        root = new Knoten<T>(value, null, null);
    }

    public BSTree(Knoten<T> root) {
        this.root = root;
    }

    @Override
    public Iterator<T> iterator() {
        return new BSTreeIterator<T>(this);
    }

    @Override
    public int size() {
        if(root == null) {return 0;}
        return root.numberOfKnoten();
    }

    @Override
    public boolean contains(Object o) {
        if(o == null) return false;
        T a = (T)o;
        Knoten<T> current = root;
        while(current != null) {
            if(current.getValue().compareTo(a) == 0) {return true;}
            if(current.getValue().compareTo(a) > 0) {current = current.getLeft();}
            else{current = current.getRight();}
        }
        return false;
    }

    public boolean add(T e) {
        if(e == null) {return false;}
        if(root == null) {
            root = new Knoten<T>(e, null, null);
            return true;
        }
        Knoten<T> current = root;
        while(true) {
            if(current.getValue().compareTo(e) == 0) {
                return false;
            }
            if(current.getValue().compareTo(e) > 0) {
                if(current.getLeft() == null) {
                    current.setLeft(new Knoten<T>(e, null, null));
                    return true;
                }
                current = current.getLeft();
            } else {
                if(current.getRight() == null) {
                    current.setRight(new Knoten<T>(e, null, null));
                    return true;
                }
                current = current.getRight();
            }
        }

    }

    public void replaceWithNull (Knoten<T> previous, boolean leftchild) {
        if(previous == null) {
            root = null;
            return;
        }
        if(leftchild) {
            previous.setLeft(null);
        } else {
            previous.setRight(null);
        }
    }

    public void replaceWithOnlyChild (Knoten<T> previous, boolean leftchild, Knoten<T> onlyChild) {
        if(previous == null) {
            root = onlyChild;
            return;
        }
        if(leftchild) {
            previous.setLeft(onlyChild);
        } else {
            previous.setRight(onlyChild);
        }
    }

    public void replaceWithNearestNext(Knoten<T> current) {
        Knoten<T> nearestNext = current.getRight();
        Knoten<T> previous = current;
        boolean replaceLeft = false;
        while(true) {
            if(nearestNext.getLeft() == null) {break;}
            previous = nearestNext;
            nearestNext = nearestNext.getLeft();
            replaceLeft = true;
        }
        current.setValue(nearestNext.getValue());
        if(nearestNext.getRight() == null) {
            replaceWithNull(previous, replaceLeft);
        } else {
            replaceWithOnlyChild(previous, replaceLeft, nearestNext.getRight());
        }
    }

    public boolean remove(Object o) {
        if(o == null) {return false;}
        T a = null;
        try {
            a = (T)o;
        }
        catch(ClassCastException e) {
            throw e;
        }
        Knoten<T> current = root;
        Knoten<T> previous = null;
        boolean wentLeft = true;
        while(current != null) {
            if(current.getValue().compareTo(a) == 0) {
                if(current.getLeft() == null && current.getRight() == null) {
                    replaceWithNull(previous, wentLeft);
                }
                else if(current.getLeft() == null ^ current.getRight() == null) {
                    replaceWithOnlyChild(previous, wentLeft, current.getLeft() == null? current.getRight():current.getLeft());
                }
                else {
                    replaceWithNearestNext(current);
                }
                return true;
            }
            if(current.getValue().compareTo(a) > 0) {
                previous = current;
                current = current.getLeft();
                wentLeft = true;
            } else {
                previous = current;
                current = current.getRight();
                wentLeft = false;
            }
        }
        return false;
    }

    @Override
    public boolean addAll(Collection c) {
        throw new UnsupportedOperationException();
    }
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException();
    }
    @Override
    public boolean removeAll(Collection c) {
        throw new UnsupportedOperationException();
    }
    public boolean retainALl(Collection c) {
        throw new UnsupportedOperationException();
    }
}