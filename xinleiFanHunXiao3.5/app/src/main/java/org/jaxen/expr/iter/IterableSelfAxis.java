package org.jaxen.expr.iter;

import java.util.Iterator;
import org.jaxen.ContextSupport;
import org.jaxen.UnsupportedAxisException;

/* loaded from: classes14.dex */
public class IterableSelfAxis extends IterableAxis {
    private static final long serialVersionUID = 8292222516706760134L;

    public IterableSelfAxis(int i) {
        super(i);
    }

    @Override // org.jaxen.expr.iter.IterableAxis
    public Iterator iterator(Object obj, ContextSupport contextSupport) throws UnsupportedAxisException {
        return contextSupport.getNavigator().getSelfAxisIterator(obj);
    }
}
