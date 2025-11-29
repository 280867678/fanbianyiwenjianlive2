package com.google.android.exoplayer2.util;

import androidx.lifecycle.SavedStateHandle;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.bt */
/* loaded from: classes5.dex */
public final class C1261bt<T> implements Collection<T> {
    public final T[] OooO0Oo;
    public final boolean OooO0o0;

    public C1261bt(T[] tArr, boolean z) {
        C1907tw.OooO0o0(tArr, SavedStateHandle.VALUES);
        this.OooO0Oo = tArr;
        this.OooO0o0 = z;
    }

    public int OooO00o() {
        return this.OooO0Oo.length;
    }

    @Override // java.util.Collection
    public boolean add(T t) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends T> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return C1406ft.OooO0o0(this.OooO0Oo, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C1907tw.OooO0o0(collection, "elements");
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
        return this.OooO0Oo.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        return C1549jw.OooO00o(this.OooO0Oo);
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
        return OooO00o();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return C1510it.OooO00o(this.OooO0Oo, this.OooO0o0);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) C1691nw.OooO0O0(this, tArr);
    }
}
