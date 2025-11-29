package com.p042a.p043a.p046c;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.a.a.c.d */
/* loaded from: classes2.dex */
public abstract class AbstractC2244d<T> implements Iterator<T> {
    /* renamed from: a */
    public abstract T mo68126a();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            return mo68126a();
        }
        throw new NoSuchElementException();
    }
}
