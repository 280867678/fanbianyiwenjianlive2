package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import java.util.Iterator;
import java.util.NoSuchElementException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.c */
/* loaded from: classes.dex */
public class C3121c<T> implements Iterator<T> {

    /* renamed from: a */
    protected final AbstractC3120b<T> f21330a;

    /* renamed from: b */
    protected int f21331b = -1;

    public C3121c(AbstractC3120b<T> bVar) {
        this.f21330a = (AbstractC3120b) C3156aa.m21635a(bVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f21331b < this.f21330a.mo21798a() - 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            AbstractC3120b<T> bVar = this.f21330a;
            int i = this.f21331b + 1;
            this.f21331b = i;
            return bVar.mo21797a(i);
        }
        int i2 = this.f21331b;
        StringBuilder sb = new StringBuilder(46);
        sb.append("Cannot advance the iterator beyond ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
    }
}
