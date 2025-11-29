package p423f.p427s;

import java.util.Collection;
import java.util.Iterator;
import p423f.p437x.p439c.C7222b;
import p423f.p437x.p439c.C7228f;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.c */
/* loaded from: classes2.dex */
public final class C7128c<T> implements Collection<T>, AbstractC7245a {

    /* renamed from: a */
    private final T[] f26303a;

    /* renamed from: b */
    private final boolean f26304b;

    public C7128c(T[] tArr, boolean z) {
        C7234l.m30617e(tArr, "values");
        this.f26303a = tArr;
        this.f26304b = z;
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
    public int mo24886b() {
        return this.f26303a.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C7138h.m30440h(this.f26303a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C7234l.m30617e(collection, "elements");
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
        return this.f26303a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C7222b.m30598a(this.f26303a);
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
        return mo24886b();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C7142k.m30480a(this.f26303a, this.f26304b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) C7228f.m30609b(this, tArr);
    }
}
