package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzju<E> extends zzgg<E> implements RandomAccess {

    /* renamed from: b */
    public static final zzju<Object> f20748b;

    /* renamed from: c */
    public E[] f20749c;

    /* renamed from: d */
    public int f20750d;

    static {
        zzju<Object> zzjuVar = new zzju<>(new Object[0], 0);
        f20748b = zzjuVar;
        zzjuVar.mo23526c();
    }

    public zzju() {
        this(new Object[10], 0);
    }

    /* renamed from: e */
    public static <E> zzju<E> m23401e() {
        return (zzju<E>) f20748b;
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    /* renamed from: a */
    public final /* synthetic */ zzid mo23404a(int i) {
        if (i >= this.f20750d) {
            return new zzju(Arrays.copyOf(this.f20749c, i), this.f20750d);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        m23809a();
        int i = this.f20750d;
        E[] eArr = this.f20749c;
        if (i == eArr.length) {
            this.f20749c = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f20749c;
        int i2 = this.f20750d;
        this.f20750d = i2 + 1;
        eArr2[i2] = e;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m23403b(int i) {
        if (i < 0 || i >= this.f20750d) {
            throw new IndexOutOfBoundsException(m23402c(i));
        }
    }

    /* renamed from: c */
    public final String m23402c(int i) {
        int i2 = this.f20750d;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        m23403b(i);
        return this.f20749c[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        int i2;
        m23809a();
        m23403b(i);
        E[] eArr = this.f20749c;
        E e = eArr[i];
        if (i < this.f20750d - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.f20750d--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        m23809a();
        m23403b(i);
        E[] eArr = this.f20749c;
        E e2 = eArr[i];
        eArr[i] = e;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20750d;
    }

    public zzju(E[] eArr, int i) {
        this.f20749c = eArr;
        this.f20750d = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        m23809a();
        if (i < 0 || i > (i2 = this.f20750d)) {
            throw new IndexOutOfBoundsException(m23402c(i));
        }
        E[] eArr = this.f20749c;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f20749c, i, eArr2, i + 1, this.f20750d - i);
            this.f20749c = eArr2;
        }
        this.f20749c[i] = e;
        this.f20750d++;
        ((AbstractList) this).modCount++;
    }
}
