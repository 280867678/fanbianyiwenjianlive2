package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ga */
/* loaded from: classes.dex */
final class C3607ga<E> extends AbstractC3507cp<E> implements RandomAccess {

    /* renamed from: a */
    private static final C3607ga<Object> f22226a;

    /* renamed from: b */
    private E[] f22227b;

    /* renamed from: c */
    private int f22228c;

    /* renamed from: d */
    public static <E> C3607ga<E> m20413d() {
        return (C3607ga<E>) f22226a;
    }

    C3607ga() {
        this(new Object[10], 0);
    }

    private C3607ga(E[] eArr, int i) {
        this.f22227b = eArr;
        this.f22228c = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        m20702n_();
        int i = this.f22228c;
        E[] eArr = this.f22227b;
        if (i == eArr.length) {
            this.f22227b = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f22227b;
        int i2 = this.f22228c;
        this.f22228c = i2 + 1;
        eArr2[i2] = e;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        m20702n_();
        if (i < 0 || i > (i2 = this.f22228c)) {
            throw new IndexOutOfBoundsException(m20414c(i));
        }
        E[] eArr = this.f22227b;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f22227b, i, eArr2, i + 1, this.f22228c - i);
            this.f22227b = eArr2;
        }
        this.f22227b[i] = e;
        this.f22228c++;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        m20415b(i);
        return this.f22227b[i];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        int i2;
        m20702n_();
        m20415b(i);
        E[] eArr = this.f22227b;
        E e = eArr[i];
        if (i < this.f22228c - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.f22228c--;
        this.modCount++;
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        m20702n_();
        m20415b(i);
        E[] eArr = this.f22227b;
        E e2 = eArr[i];
        eArr[i] = e;
        this.modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22228c;
    }

    /* renamed from: b */
    private final void m20415b(int i) {
        if (i < 0 || i >= this.f22228c) {
            throw new IndexOutOfBoundsException(m20414c(i));
        }
    }

    /* renamed from: c */
    private final String m20414c(int i) {
        int i2 = this.f22228c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3564el mo20416a(int i) {
        if (i >= this.f22228c) {
            return new C3607ga(Arrays.copyOf(this.f22227b, i), this.f22228c);
        }
        throw new IllegalArgumentException();
    }

    static {
        C3607ga<Object> gaVar = new C3607ga<>(new Object[0], 0);
        f22226a = gaVar;
        gaVar.mo20529b();
    }
}
