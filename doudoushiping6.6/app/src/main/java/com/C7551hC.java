package com;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ۢۖۖۢۖۖۖۢۢۖۖۖۢۖۢۢۖۖۖۖۖۖۢۖۖۖۢۖۢۖ */
/* renamed from: com.hC */
/* loaded from: classes6.dex */
public final class C7551hC implements Set<Map.Entry<K, V>> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4551eE f25265a;

    public C7551hC(AbstractC4551eE eEVar) {
        this.f25265a = eEVar;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
        int c = this.f25265a.m55427c();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            this.f25265a.m55434a((AbstractC4551eE) entry.getKey(), entry.getValue());
        }
        return c != this.f25265a.m55427c();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f25265a.m55439a();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        int a = this.f25265a.m55435a(entry.getKey());
        if (a < 0) {
            return false;
        }
        return C5194gY.m52368a(this.f25265a.m55437a(a, 1), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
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
        for (int c = this.f25265a.m55427c() - 1; c >= 0; c--) {
            Object a = this.f25265a.m55437a(c, 0);
            Object a2 = this.f25265a.m55437a(c, 1);
            i += (a == null ? 0 : a.hashCode()) ^ (a2 == null ? 0 : a2.hashCode());
        }
        return i;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f25265a.m55427c() == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new C7553hE(this.f25265a);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public int size() {
        return this.f25265a.m55427c();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        throw new UnsupportedOperationException();
    }
}
