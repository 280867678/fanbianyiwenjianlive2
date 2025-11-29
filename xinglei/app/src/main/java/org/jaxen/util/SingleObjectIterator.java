package org.jaxen.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public class SingleObjectIterator implements Iterator {
    private Object object;
    private boolean seen = false;

    public SingleObjectIterator(Object obj) {
        this.object = obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return !this.seen;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (hasNext()) {
            this.seen = true;
            return this.object;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
