package org.jaxen.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jaxen.JaxenRuntimeException;
import org.jaxen.Navigator;

public class AncestorOrSelfAxisIterator implements Iterator {
    private Object contextNode;
    private Navigator navigator;

    public AncestorOrSelfAxisIterator(Object obj, Navigator navigator) {
        this.contextNode = obj;
        this.navigator = navigator;
    }

    public boolean hasNext() {
        return this.contextNode != null;
    }

    public Object next() {
        try {
            if (hasNext()) {
                Object obj = this.contextNode;
                this.contextNode = this.navigator.getParentNode(this.contextNode);
                return obj;
            }
            throw new NoSuchElementException("Exhausted ancestor-or-self axis");
        } catch (Throwable e) {
            throw new JaxenRuntimeException(e);
        }
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
