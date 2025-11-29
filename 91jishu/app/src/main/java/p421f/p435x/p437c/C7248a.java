package p421f.p435x.p437c;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.x.c.a */
/* loaded from: classes2.dex */
final class C7248a<T> implements Iterator<T>, AbstractC7272a {

    /* renamed from: a */
    private int f29177a;

    /* renamed from: b */
    private final T[] f29178b;

    public C7248a(T[] tArr) {
        C7261l.m1863e(tArr, "array");
        this.f29178b = tArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f29177a < this.f29178b.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f29178b;
            int i = this.f29177a;
            this.f29177a = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f29177a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
