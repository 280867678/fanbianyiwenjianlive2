package org.jaxen.util;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Set;
import org.jaxen.Navigator;

/* loaded from: classes12.dex */
public abstract class StackedIterator implements Iterator {
    private Navigator navigator;
    private LinkedList iteratorStack = new LinkedList();
    private Set created = new HashSet();

    protected abstract Iterator createIterator(Object obj);

    public StackedIterator(Object obj, Navigator navigator) {
        init(obj, navigator);
    }

    protected StackedIterator() {
    }

    protected void init(Object obj, Navigator navigator) {
        this.navigator = navigator;
    }

    protected Iterator internalCreateIterator(Object obj) {
        if (this.created.contains(obj)) {
            return null;
        }
        this.created.add(obj);
        return createIterator(obj);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Iterator currentIterator = currentIterator();
        if (currentIterator == null) {
            return false;
        }
        return currentIterator.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() throws NoSuchElementException {
        if (hasNext()) {
            Object next = currentIterator().next();
            pushIterator(internalCreateIterator(next));
            return next;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    protected void pushIterator(Iterator it2) {
        if (it2 != null) {
            this.iteratorStack.addFirst(it2);
        }
    }

    private Iterator currentIterator() {
        while (this.iteratorStack.size() > 0) {
            Iterator it2 = (Iterator) this.iteratorStack.getFirst();
            if (it2.hasNext()) {
                return it2;
            }
            this.iteratorStack.removeFirst();
        }
        return null;
    }

    protected Navigator getNavigator() {
        return this.navigator;
    }
}
