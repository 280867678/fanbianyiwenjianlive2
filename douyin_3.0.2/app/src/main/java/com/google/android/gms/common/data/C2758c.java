package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Iterator;
import java.util.NoSuchElementException;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.c */
/* loaded from: classes.dex */
public class C2758c<T> implements Iterator<T> {

    /* renamed from: a */
    protected final AbstractC2757b<T> f19304a;

    /* renamed from: b */
    protected int f19305b = -1;

    public C2758c(AbstractC2757b<T> bVar) {
        this.f19304a = (AbstractC2757b) C2793aa.m19050a(bVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f19305b < this.f19304a.mo19213a() - 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            AbstractC2757b<T> bVar = this.f19304a;
            int i = this.f19305b + 1;
            this.f19305b = i;
            return bVar.mo19212a(i);
        }
        int i2 = this.f19305b;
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
