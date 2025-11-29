package p426f.p440x.p442c;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.x.c.a */
/* loaded from: classes2.dex */
final class C7590a<T> implements Iterator<T>, AbstractC7615a {

    /* renamed from: a */
    private int f29935a;

    /* renamed from: b */
    private final T[] f29936b;

    public C7590a(T[] tArr) {
        C7603l.m1980e(tArr, "array");
        this.f29936b = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29935a < this.f29936b.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f29936b;
            int i = this.f29935a;
            this.f29935a = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f29935a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
