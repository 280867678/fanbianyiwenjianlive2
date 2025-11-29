package org.jaxen.util;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jaxen.JaxenConstants;
import org.jaxen.JaxenRuntimeException;
import org.jaxen.Navigator;
import org.jaxen.UnsupportedAxisException;

public class FollowingAxisIterator implements Iterator {
    private Object contextNode;
    private Iterator currentSibling = JaxenConstants.EMPTY_ITERATOR;
    private Navigator navigator;
    private Iterator siblings;

    public FollowingAxisIterator(Object obj, Navigator navigator) throws UnsupportedAxisException {
        this.contextNode = obj;
        this.navigator = navigator;
        this.siblings = navigator.getFollowingSiblingAxisIterator(obj);
    }

    private boolean goForward() {
        while (!this.siblings.hasNext()) {
            if (!goUp()) {
                return false;
            }
        }
        this.currentSibling = new DescendantOrSelfAxisIterator(this.siblings.next(), this.navigator);
        return true;
    }

    private boolean goUp() {
        Object obj = this.contextNode;
        if (obj != null) {
            if (!this.navigator.isDocument(obj)) {
                try {
                    this.contextNode = this.navigator.getParentNode(this.contextNode);
                    if (this.contextNode == null || this.navigator.isDocument(this.contextNode)) {
                        return false;
                    }
                    this.siblings = this.navigator.getFollowingSiblingAxisIterator(this.contextNode);
                    return true;
                } catch (Throwable e) {
                    throw new JaxenRuntimeException(e);
                }
            }
        }
        return false;
    }

    public boolean hasNext() {
        while (!this.currentSibling.hasNext()) {
            if (!goForward()) {
                return false;
            }
        }
        return true;
    }

    public Object next() throws NoSuchElementException {
        if (hasNext()) {
            return this.currentSibling.next();
        }
        throw new NoSuchElementException();
    }

    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }
}
