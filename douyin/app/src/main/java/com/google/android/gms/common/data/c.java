package com.google.android.gms.common.data;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import java.util.Iterator;
import java.util.NoSuchElementException;

@KeepForSdk
/* loaded from: classes.dex */
public class c<T> implements Iterator<T> {
    protected final b<T> o0;
    protected int p0 = -1;

    public c(b<T> bVar) {
        this.o0 = (b) a0.a(bVar);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.p0 < this.o0.getCount() - 1;
    }

    @Override // java.util.Iterator
    public T next() {
        if (hasNext()) {
            b<T> bVar = this.o0;
            int i = this.p0 + 1;
            this.p0 = i;
            return bVar.get(i);
        }
        int i2 = this.p0;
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
