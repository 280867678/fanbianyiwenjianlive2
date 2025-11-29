package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.eg */
/* loaded from: classes.dex */
public final class C3559eg extends AbstractC3507cp<Integer> implements AbstractC3562ej, AbstractC3604fy, RandomAccess {

    /* renamed from: a */
    private static final C3559eg f22157a;

    /* renamed from: b */
    private int[] f22158b;

    /* renamed from: c */
    private int f22159c;

    /* renamed from: d */
    public static C3559eg m20535d() {
        return f22157a;
    }

    C3559eg() {
        this(new int[10], 0);
    }

    private C3559eg(int[] iArr, int i) {
        this.f22158b = iArr;
        this.f22159c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m20702n_();
        if (i2 >= i) {
            int[] iArr = this.f22158b;
            System.arraycopy(iArr, i2, iArr, i, this.f22159c - i2);
            this.f22159c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3559eg)) {
            return super.equals(obj);
        }
        C3559eg egVar = (C3559eg) obj;
        if (this.f22159c != egVar.f22159c) {
            return false;
        }
        int[] iArr = egVar.f22158b;
        for (int i = 0; i < this.f22159c; i++) {
            if (this.f22158b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f22159c; i2++) {
            i = (i * 31) + this.f22158b[i2];
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3562ej
    /* renamed from: b */
    public final AbstractC3562ej mo20416a(int i) {
        if (i >= this.f22159c) {
            return new C3559eg(Arrays.copyOf(this.f22158b, i), this.f22159c);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public final int m20536c(int i) {
        m20533e(i);
        return this.f22158b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22159c;
    }

    /* renamed from: d */
    public final void m20534d(int i) {
        m20702n_();
        int i2 = this.f22159c;
        int[] iArr = this.f22158b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f22158b = iArr2;
        }
        int[] iArr3 = this.f22158b;
        int i3 = this.f22159c;
        this.f22159c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m20702n_();
        C3558ef.m20543a(collection);
        if (!(collection instanceof C3559eg)) {
            return super.addAll(collection);
        }
        C3559eg egVar = (C3559eg) collection;
        int i = egVar.f22159c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22159c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.f22158b;
            if (i3 > iArr.length) {
                this.f22158b = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(egVar.f22158b, 0, this.f22158b, this.f22159c, egVar.f22159c);
            this.f22159c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m20702n_();
        for (int i = 0; i < this.f22159c; i++) {
            if (obj.equals(Integer.valueOf(this.f22158b[i]))) {
                int[] iArr = this.f22158b;
                System.arraycopy(iArr, i + 1, iArr, i, (this.f22159c - i) - 1);
                this.f22159c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    private final void m20533e(int i) {
        if (i < 0 || i >= this.f22159c) {
            throw new IndexOutOfBoundsException(m20532f(i));
        }
    }

    /* renamed from: f */
    private final String m20532f(int i) {
        int i2 = this.f22159c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        m20702n_();
        m20533e(i);
        int[] iArr = this.f22158b;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m20702n_();
        m20533e(i);
        int[] iArr = this.f22158b;
        int i3 = iArr[i];
        if (i < this.f22159c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.f22159c--;
        this.modCount++;
        return Integer.valueOf(i3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        m20702n_();
        if (i < 0 || i > (i2 = this.f22159c)) {
            throw new IndexOutOfBoundsException(m20532f(i));
        }
        int[] iArr = this.f22158b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f22158b, i, iArr2, i + 1, this.f22159c - i);
            this.f22158b = iArr2;
        }
        this.f22158b[i] = intValue;
        this.f22159c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m20534d(((Integer) obj).intValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(m20536c(i));
    }

    static {
        C3559eg egVar = new C3559eg(new int[0], 0);
        f22157a = egVar;
        egVar.mo20529b();
    }
}
