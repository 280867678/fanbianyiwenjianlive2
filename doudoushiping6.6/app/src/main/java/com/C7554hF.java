package com;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: ۢۖۢۢۢۖۖۖۖۖۢۖۖۢۢۢۖۖۢۢۢۖۢۖۖۖۖۢۢۢ */
/* renamed from: com.hF */
/* loaded from: classes6.dex */
public final class C7554hF implements Collection<V> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4551eE f25271a;

    public C7554hF(AbstractC4551eE eEVar) {
        this.f25271a = eEVar;
    }

    @Override // java.util.Collection
    public boolean add(V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends V> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public void clear() {
        this.f25271a.m55439a();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f25271a.m55428b(obj) >= 0;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!contains(it2.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f25271a.m55427c() == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return new C7550hB(this.f25271a, 1);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        int b = this.f25271a.m55428b(obj);
        if (b < 0) {
            return false;
        }
        this.f25271a.m55438a(b);
        return true;
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        int c = this.f25271a.m55427c();
        int i = 0;
        boolean z = false;
        while (i < c) {
            if (collection.contains(this.f25271a.m55437a(i, 1))) {
                this.f25271a.m55438a(i);
                i--;
                c--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        int c = this.f25271a.m55427c();
        int i = 0;
        boolean z = false;
        while (i < c) {
            if (!collection.contains(this.f25271a.m55437a(i, 1))) {
                this.f25271a.m55438a(i);
                i--;
                c--;
                z = true;
            }
            i++;
        }
        return z;
    }

    @Override // java.util.Collection
    public int size() {
        return this.f25271a.m55427c();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.f25271a.m55429b(1);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.f25271a.m55431a(tArr, 1);
    }
}
