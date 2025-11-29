package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Iterator;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class TransformedIterator<F, T> implements Iterator<T> {

    /* renamed from: a */
    public final Iterator<? extends F> f25600a;

    public TransformedIterator(Iterator<? extends F> it) {
        Preconditions.m19035a(it);
        this.f25600a = it;
    }

    /* renamed from: a */
    public abstract T mo17646a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25600a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return mo17646a(this.f25600a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f25600a.remove();
    }
}
