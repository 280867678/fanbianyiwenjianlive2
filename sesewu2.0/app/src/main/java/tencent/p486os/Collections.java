package tencent.p486os;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import tencent.p703vs.ArrayIterator;
import tencent.p703vs.C5964j;
import tencent.p703vs.CollectionToArray;

/* renamed from: tencent.os.a */
/* loaded from: classes.dex */
public final class Collections<T> implements Collection<T> {

    /* renamed from: a */
    public final T[] f16598a;

    /* renamed from: b */
    public final boolean f16599b;

    public Collections(T[] tArr, boolean z) {
        C5964j.m2153e(tArr, "values");
        this.f16598a = tArr;
        this.f16599b = z;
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
        int i;
        T[] tArr = this.f16598a;
        C5964j.m2153e(tArr, "<this>");
        C5964j.m2153e(tArr, "<this>");
        if (obj == null) {
            int length = tArr.length;
            i = 0;
            while (i < length) {
                i++;
                if (tArr[i] == null) {
                    break;
                }
            }
            i = -1;
        } else {
            int length2 = tArr.length;
            int i2 = 0;
            while (i2 < length2) {
                i2++;
                if (C5964j.m2157a(obj, tArr[i2])) {
                    i = i2;
                    break;
                }
            }
            i = -1;
        }
        return i >= 0;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> collection) {
        C5964j.m2153e(collection, "elements");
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
        return this.f16598a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<T> iterator() {
        T[] tArr = this.f16598a;
        C5964j.m2153e(tArr, "array");
        return new ArrayIterator(tArr);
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
    public final int size() {
        return this.f16598a.length;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        T[] tArr = this.f16598a;
        boolean z = this.f16599b;
        C5964j.m2153e(tArr, "<this>");
        if (z && C5964j.m2157a(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        C5964j.m2154d(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        C5964j.m2153e(tArr, "array");
        return (T[]) CollectionToArray.m2158b(this, tArr);
    }
}
