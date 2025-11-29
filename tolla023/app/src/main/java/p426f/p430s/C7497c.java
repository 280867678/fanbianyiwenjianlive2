package p426f.p430s;

import java.util.Collection;
import java.util.Iterator;
import p426f.p440x.p442c.C7591b;
import p426f.p440x.p442c.C7597f;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.c */
/* loaded from: classes2.dex */
public final class C7497c<T> implements Collection<T>, AbstractC7615a {

    /* renamed from: a */
    private final T[] f29910a;

    /* renamed from: b */
    private final boolean f29911b;

    public C7497c(T[] tArr, boolean z) {
        C7603l.m1980e(tArr, "values");
        this.f29910a = tArr;
        this.f29911b = z;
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
    public int m2181b() {
        return this.f29910a.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C7507h.m2149i(this.f29910a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7603l.m1980e(collection, "elements");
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
        return this.f29910a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C7591b.m1996a(this.f29910a);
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
        return m2181b();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C7511k.m2106a(this.f29910a, this.f29911b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) C7597f.m1988b(this, tArr);
    }
}
