package org.jaxen.util;

import org.jaxen.Navigator;

public class DescendantOrSelfAxisIterator extends DescendantAxisIterator {
    public DescendantOrSelfAxisIterator(Object obj, Navigator navigator) {
        super(navigator, new SingleObjectIterator(obj));
    }
}
