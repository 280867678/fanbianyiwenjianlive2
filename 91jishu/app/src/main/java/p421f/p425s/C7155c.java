package p421f.p425s;

import java.util.Collection;
import java.util.Iterator;
import p421f.p435x.p437c.C7249b;
import p421f.p435x.p437c.C7255f;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.c */
/* loaded from: classes2.dex */
public final class C7155c<T> implements Collection<T>, AbstractC7272a {

    /* renamed from: a */
    private final T[] f29152a;

    /* renamed from: b */
    private final boolean f29153b;

    public C7155c(T[] tArr, boolean z) {
        C7261l.m1863e(tArr, "values");
        this.f29152a = tArr;
        this.f29153b = z;
    }

    @Override // java.util.Collection
    public boolean add(T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public int m2057b() {
        return this.f29152a.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C7165h.m2026h(this.f29152a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7261l.m1863e(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f29152a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C7249b.m1879a(this.f29152a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m2057b();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C7169k.m1986a(this.f29152a, this.f29153b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) C7255f.m1871b(this, tArr);
    }
}
