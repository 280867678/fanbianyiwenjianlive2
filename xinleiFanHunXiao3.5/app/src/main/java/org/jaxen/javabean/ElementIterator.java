package org.jaxen.javabean;

import java.util.Iterator;

/* loaded from: classes14.dex */
public class ElementIterator implements Iterator {
    private Iterator iterator;
    private String name;
    private Element parent;

    public ElementIterator(Element element, String str, Iterator it2) {
        this.parent = element;
        this.name = str;
        this.iterator = it2;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.iterator.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return new Element(this.parent, this.name, this.iterator.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
