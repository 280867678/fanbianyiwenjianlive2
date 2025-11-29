package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class ForwardingIterator<T> extends ForwardingObject implements Iterator<T> {
    @Override // java.util.Iterator
    public boolean hasNext() {
        return mo16793q().hasNext();
    }

    public T next() {
        return mo16793q().next();
    }

    @Override // com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public abstract Iterator<T> mo16793q();

    public void remove() {
        mo16793q().remove();
    }
}
