package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ga */
/* loaded from: classes.dex */
final class C3244ga<E> extends AbstractC3144cp<E> implements RandomAccess {

    /* renamed from: a */
    private static final C3244ga<Object> f20200a;

    /* renamed from: b */
    private E[] f20201b;

    /* renamed from: c */
    private int f20202c;

    /* renamed from: d */
    public static <E> C3244ga<E> m17828d() {
        return (C3244ga<E>) f20200a;
    }

    C3244ga() {
        this(new Object[10], 0);
    }

    private C3244ga(E[] eArr, int i) {
        this.f20201b = eArr;
        this.f20202c = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        m18117o_();
        int i = this.f20202c;
        E[] eArr = this.f20201b;
        if (i == eArr.length) {
            this.f20201b = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f20201b;
        int i2 = this.f20202c;
        this.f20202c = i2 + 1;
        eArr2[i2] = e;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        m18117o_();
        if (i < 0 || i > (i2 = this.f20202c)) {
            throw new IndexOutOfBoundsException(m17829c(i));
        }
        E[] eArr = this.f20201b;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f20201b, i, eArr2, i + 1, this.f20202c - i);
            this.f20201b = eArr2;
        }
        this.f20201b[i] = e;
        this.f20202c++;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        m17830b(i);
        return this.f20201b[i];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        int i2;
        m18117o_();
        m17830b(i);
        E[] eArr = this.f20201b;
        E e = eArr[i];
        if (i < this.f20202c - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.f20202c--;
        this.modCount++;
        return e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        m18117o_();
        m17830b(i);
        E[] eArr = this.f20201b;
        E e2 = eArr[i];
        eArr[i] = e;
        this.modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20202c;
    }

    /* renamed from: b */
    private final void m17830b(int i) {
        if (i < 0 || i >= this.f20202c) {
            throw new IndexOutOfBoundsException(m17829c(i));
        }
    }

    /* renamed from: c */
    private final String m17829c(int i) {
        int i2 = this.f20202c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3201el mo17831a(int i) {
        if (i >= this.f20202c) {
            return new C3244ga(Arrays.copyOf(this.f20201b, i), this.f20202c);
        }
        throw new IllegalArgumentException();
    }

    static {
        C3244ga<Object> gaVar = new C3244ga<>(new Object[0], 0);
        f20200a = gaVar;
        gaVar.mo17944b();
    }
}
