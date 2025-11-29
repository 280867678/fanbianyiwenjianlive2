package org.jaxen.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.jaxen.JaxenConstants;
import org.jaxen.JaxenRuntimeException;
import org.jaxen.Navigator;
import org.jaxen.UnsupportedAxisException;

public class PrecedingAxisIterator implements Iterator {
    private Iterator ancestorOrSelf;
    private ListIterator childrenOrSelf = JaxenConstants.EMPTY_LIST_ITERATOR;
    private Navigator navigator;
    private Iterator precedingSibling = JaxenConstants.EMPTY_ITERATOR;
    private ArrayList stack = new ArrayList();

    public PrecedingAxisIterator(Object obj, Navigator navigator) throws UnsupportedAxisException {
        this.navigator = navigator;
        this.ancestorOrSelf = navigator.getAncestorOrSelfAxisIterator(obj);
    }

    public boolean hasNext() {
        while (!this.childrenOrSelf.hasPrevious()) {
            try {
                if (this.stack.isEmpty()) {
                    while (!this.precedingSibling.hasNext()) {
                        if (!this.ancestorOrSelf.hasNext()) {
                            return false;
                        }
                        this.precedingSibling = new PrecedingSiblingAxisIterator(this.ancestorOrSelf.next(), this.navigator);
                    }
                    this.childrenOrSelf = childrenOrSelf(this.precedingSibling.next());
                } else {
                    this.childrenOrSelf = (ListIterator) this.stack.remove(this.stack.size() - 1);
                }
            } catch (Throwable e) {
                throw new JaxenRuntimeException(e);
            }
        }
        return true;
    }

    private ListIterator childrenOrSelf(Object obj) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj);
            obj = this.navigator.getChildAxisIterator(obj);
            if (obj != null) {
                while (obj.hasNext()) {
                    arrayList.add(obj.next());
                }
            }
            return arrayList.listIterator(arrayList.size());
        } catch (Object obj2) {
            throw new JaxenRuntimeException(obj2);
        }
    }

    public Object next() throws NoSuchElementException {
        if (hasNext()) {
            while (true) {
                Object previous = this.childrenOrSelf.previous();
                if (!this.childrenOrSelf.hasPrevious()) {
                    return previous;
                }
                this.stack.add(this.childrenOrSelf);
                this.childrenOrSelf = childrenOrSelf(previous);
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
}
