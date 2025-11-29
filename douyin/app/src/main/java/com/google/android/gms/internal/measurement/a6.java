package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class a6<E> extends p2<E> implements RandomAccess {
    private static final a6<Object> r0;
    private E[] p0;
    private int q0;

    static {
        a6<Object> a6Var = new a6<>(new Object[0], 0);
        r0 = a6Var;
        a6Var.Q();
    }

    a6() {
        this(new Object[10], 0);
    }

    public static <E> a6<E> b() {
        return (a6<E>) r0;
    }

    private final void h(int i) {
        if (i < 0 || i >= this.q0) {
            throw new IndexOutOfBoundsException(i(i));
        }
    }

    private final String i(int i) {
        int i2 = this.q0;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        a();
        int i = this.q0;
        E[] eArr = this.p0;
        if (i == eArr.length) {
            this.p0 = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.p0;
        int i2 = this.q0;
        this.q0 = i2 + 1;
        eArr2[i2] = e;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        h(i);
        return this.p0[i];
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        int i2;
        a();
        h(i);
        E[] eArr = this.p0;
        E e = eArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        a();
        h(i);
        E[] eArr = this.p0;
        E e2 = eArr[i];
        eArr[i] = e;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final /* synthetic */ l4 zza(int i) {
        if (i >= this.q0) {
            return new a6(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    private a6(E[] eArr, int i) {
        this.p0 = eArr;
        this.q0 = i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        E[] eArr = this.p0;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.p0, i, eArr2, i + 1, this.q0 - i);
            this.p0 = eArr2;
        }
        this.p0[i] = e;
        this.q0++;
        ((AbstractList) this).modCount++;
    }
}
