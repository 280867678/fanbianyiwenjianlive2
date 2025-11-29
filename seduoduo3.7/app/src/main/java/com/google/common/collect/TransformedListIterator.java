package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Iterator;
import java.util.ListIterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class TransformedListIterator<F, T> extends TransformedIterator<F, T> implements ListIterator<T> {
    public TransformedListIterator(ListIterator<? extends F> listIterator) {
        super(listIterator);
    }

    /* renamed from: a */
    public final ListIterator<? extends F> m17645a() {
        return Iterators.m18284a((Iterator) this.f25600a);
    }

    @Override // java.util.ListIterator
    public void add(T t) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return m17645a().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return m17645a().nextIndex();
    }

    @Override // java.util.ListIterator
    public final T previous() {
        return mo17646a(m17645a().previous());
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return m17645a().previousIndex();
    }

    public void set(T t) {
        throw new UnsupportedOperationException();
    }
}
