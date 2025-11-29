package org.jaxen.util;

import org.jaxen.Navigator;

/* loaded from: classes12.dex */
public class AncestorAxisIterator extends AncestorOrSelfAxisIterator {
    public AncestorAxisIterator(Object obj, Navigator navigator) {
        super(obj, navigator);
        next();
    }
}
