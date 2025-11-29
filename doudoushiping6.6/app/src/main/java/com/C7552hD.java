package com;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ۖۖۢۖۖۖۖۖۢۢۖۢۖۖۢۖۖۢۢۢۢۢۢۖۖۖۖۢۖۢ */
/* renamed from: com.hD */
/* loaded from: classes6.dex */
public final class C7552hD implements Set<K> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4551eE f25266a;

    public C7552hD(AbstractC4551eE eEVar) {
        this.f25266a = eEVar;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(K k) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends K> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f25266a.m55439a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f25266a.m55435a(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Map b = this.f25266a.m55430b();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!b.containsKey(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        return AbstractC4551eE.m55432a((Set) this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        int i = 0;
        for (int c = this.f25266a.m55427c() - 1; c >= 0; c--) {
            Object a = this.f25266a.m55437a(c, 0);
            i += a == null ? 0 : a.hashCode();
        }
        return i;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f25266a.m55427c() == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<K> iterator() {
        return new C7550hB(this.f25266a, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        int a = this.f25266a.m55435a(obj);
        if (a < 0) {
            return false;
        }
        this.f25266a.m55438a(a);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        Map b = this.f25266a.m55430b();
        int size = b.size();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            b.remove(it2.next());
        }
        return size != b.size();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return AbstractC4551eE.m55433a(this.f25266a.m55430b(), collection);
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f25266a.m55427c();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return this.f25266a.m55429b(0);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f25266a.m55431a(tArr, 0);
    }
}
