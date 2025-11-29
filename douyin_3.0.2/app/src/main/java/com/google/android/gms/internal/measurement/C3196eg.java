package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eg */
/* loaded from: classes.dex */
public final class C3196eg extends AbstractC3144cp<Integer> implements AbstractC3199ej, AbstractC3241fy, RandomAccess {

    /* renamed from: a */
    private static final C3196eg f20131a;

    /* renamed from: b */
    private int[] f20132b;

    /* renamed from: c */
    private int f20133c;

    /* renamed from: d */
    public static C3196eg m17950d() {
        return f20131a;
    }

    C3196eg() {
        this(new int[10], 0);
    }

    private C3196eg(int[] iArr, int i) {
        this.f20132b = iArr;
        this.f20133c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m18117o_();
        if (i2 >= i) {
            int[] iArr = this.f20132b;
            System.arraycopy(iArr, i2, iArr, i, this.f20133c - i2);
            this.f20133c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3196eg)) {
            return super.equals(obj);
        }
        C3196eg egVar = (C3196eg) obj;
        if (this.f20133c != egVar.f20133c) {
            return false;
        }
        int[] iArr = egVar.f20132b;
        for (int i = 0; i < this.f20133c; i++) {
            if (this.f20132b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20133c; i2++) {
            i = (i * 31) + this.f20132b[i2];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3199ej
    /* renamed from: b */
    public final AbstractC3199ej mo17831a(int i) {
        if (i >= this.f20133c) {
            return new C3196eg(Arrays.copyOf(this.f20132b, i), this.f20133c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public final int m17951c(int i) {
        m17948e(i);
        return this.f20132b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20133c;
    }

    /* renamed from: d */
    public final void m17949d(int i) {
        m18117o_();
        int i2 = this.f20133c;
        int[] iArr = this.f20132b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f20132b = iArr2;
        }
        int[] iArr3 = this.f20132b;
        int i3 = this.f20133c;
        this.f20133c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m18117o_();
        C3195ef.m17958a(collection);
        if (!(collection instanceof C3196eg)) {
            return super.addAll(collection);
        }
        C3196eg egVar = (C3196eg) collection;
        int i = egVar.f20133c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20133c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.f20132b;
            if (i3 > iArr.length) {
                this.f20132b = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(egVar.f20132b, 0, this.f20132b, this.f20133c, egVar.f20133c);
            this.f20133c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m18117o_();
        for (int i = 0; i < this.f20133c; i++) {
            if (obj.equals(Integer.valueOf(this.f20132b[i]))) {
                int[] iArr = this.f20132b;
                System.arraycopy(iArr, i + 1, iArr, i, (this.f20133c - i) - 1);
                this.f20133c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private final void m17948e(int i) {
        if (i < 0 || i >= this.f20133c) {
            throw new IndexOutOfBoundsException(m17947f(i));
        }
    }

    /* renamed from: f */
    private final String m17947f(int i) {
        int i2 = this.f20133c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        m18117o_();
        m17948e(i);
        int[] iArr = this.f20132b;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m18117o_();
        m17948e(i);
        int[] iArr = this.f20132b;
        int i3 = iArr[i];
        if (i < this.f20133c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.f20133c--;
        this.modCount++;
        return Integer.valueOf(i3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        m18117o_();
        if (i < 0 || i > (i2 = this.f20133c)) {
            throw new IndexOutOfBoundsException(m17947f(i));
        }
        int[] iArr = this.f20132b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f20132b, i, iArr2, i + 1, this.f20133c - i);
            this.f20132b = iArr2;
        }
        this.f20132b[i] = intValue;
        this.f20133c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m17949d(((Integer) obj).intValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(m17951c(i));
    }

    static {
        C3196eg egVar = new C3196eg(new int[0], 0);
        f20131a = egVar;
        egVar.mo17944b();
    }
}
