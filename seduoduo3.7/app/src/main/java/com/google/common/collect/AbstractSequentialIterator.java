package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.NoSuchElementException;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {

    /* renamed from: a */
    public T f24807a;

    public AbstractSequentialIterator(T t) {
        this.f24807a = t;
    }

    /* renamed from: a */
    public abstract T mo17788a(T t);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f24807a != null;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (hasNext()) {
            try {
                return this.f24807a;
            } finally {
                this.f24807a = mo17788a(this.f24807a);
            }
        } else {
            throw new NoSuchElementException();
        }
    }
}
