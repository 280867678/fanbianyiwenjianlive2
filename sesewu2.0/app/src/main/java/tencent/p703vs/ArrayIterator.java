package tencent.p703vs;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: tencent.vs.a */
/* loaded from: classes.dex */
public final class ArrayIterator<T> implements Iterator<T> {

    /* renamed from: a */
    public final T[] f22766a;

    /* renamed from: b */
    public int f22767b;

    public ArrayIterator(T[] tArr) {
        C5964j.m2153e(tArr, "array");
        this.f22766a = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f22767b < this.f22766a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f22766a;
            int i = this.f22767b;
            this.f22767b = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f22767b--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
