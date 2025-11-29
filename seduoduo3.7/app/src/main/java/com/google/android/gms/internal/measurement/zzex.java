package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public abstract class zzex<E> extends AbstractCollection<E> implements Serializable {

    /* renamed from: a */
    public static final Object[] f20451a = new Object[0];

    /* renamed from: a */
    public int mo23823a(Object[] objArr, int i) {
        zzfs zzfsVar = (zzfs) iterator();
        while (zzfsVar.hasNext()) {
            i++;
            objArr[i] = zzfsVar.next();
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public abstract boolean contains(Object obj);

    /* renamed from: e */
    public Object[] mo23826e() {
        return null;
    }

    /* renamed from: h */
    public int mo23825h() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: i */
    public int mo23824i() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: j */
    public abstract boolean mo23821j();

    /* renamed from: l */
    public abstract zzfs<E> iterator();

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    @Deprecated
    public final boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return toArray(f20451a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final <T> T[] toArray(T[] tArr) {
        zzdw.m23895a(tArr);
        int size = size();
        if (tArr.length < size) {
            Object[] e = mo23826e();
            if (e != null) {
                return (T[]) Arrays.copyOfRange(e, mo23825h(), mo23824i(), tArr.getClass());
            }
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        mo23823a(tArr, 0);
        return tArr;
    }
}
