package p423f.p437x.p439c;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.x.c.a */
/* loaded from: classes2.dex */
final class C7221a<T> implements Iterator<T>, AbstractC7245a {

    /* renamed from: a */
    private int f26328a;

    /* renamed from: b */
    private final T[] f26329b;

    public C7221a(T[] tArr) {
        C7234l.m30617e(tArr, "array");
        this.f26329b = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f26328a < this.f26329b.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f26329b;
            int i = this.f26328a;
            this.f26328a = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f26328a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
