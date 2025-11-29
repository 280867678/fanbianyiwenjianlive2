package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.iw */
/* loaded from: classes5.dex */
public final class C1513iw<T> implements Iterator<T> {
    public int OooO0Oo;
    public final T[] OooO0o0;

    public C1513iw(T[] tArr) {
        C1907tw.OooO0o0(tArr, "array");
        this.OooO0o0 = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooO0Oo < this.OooO0o0.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.OooO0o0;
            int i = this.OooO0Oo;
            this.OooO0Oo = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.OooO0Oo--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
