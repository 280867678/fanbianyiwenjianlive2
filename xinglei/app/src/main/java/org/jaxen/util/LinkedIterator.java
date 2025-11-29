package org.jaxen.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public class LinkedIterator implements Iterator {
    private List iterators = new ArrayList();
    private int cur = 0;

    public void addIterator(Iterator it2) {
        this.iterators.add(it2);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.cur >= this.iterators.size()) {
            return false;
        }
        boolean hasNext = ((Iterator) this.iterators.get(this.cur)).hasNext();
        if (hasNext || this.cur >= this.iterators.size()) {
            return hasNext;
        }
        this.cur++;
        return hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            return ((Iterator) this.iterators.get(this.cur)).next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
