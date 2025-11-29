package org.jaxen.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jaxen.JaxenRuntimeException;
import org.jaxen.Navigator;
import org.jaxen.UnsupportedAxisException;

/* loaded from: classes14.dex */
public class DescendantAxisIterator implements Iterator {
    private Iterator children;
    private Navigator navigator;
    private ArrayList stack;

    public DescendantAxisIterator(Object obj, Navigator navigator) throws UnsupportedAxisException {
        this(navigator, navigator.getChildAxisIterator(obj));
    }

    public DescendantAxisIterator(Navigator navigator, Iterator it2) {
        this.stack = new ArrayList();
        this.navigator = navigator;
        this.children = it2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (!this.children.hasNext()) {
            if (this.stack.isEmpty()) {
                return false;
            }
            ArrayList arrayList = this.stack;
            this.children = (Iterator) arrayList.remove(arrayList.size() - 1);
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            if (hasNext()) {
                Object next = this.children.next();
                this.stack.add(this.children);
                this.children = this.navigator.getChildAxisIterator(next);
                return next;
            }
            throw new NoSuchElementException();
        } catch (UnsupportedAxisException e) {
            throw new JaxenRuntimeException(e);
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
