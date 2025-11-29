package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.do */
/* loaded from: classes.dex */
final class C3170do extends AbstractC3144cp<Double> implements AbstractC3201el<Double>, AbstractC3241fy, RandomAccess {

    /* renamed from: a */
    private static final C3170do f20072a;

    /* renamed from: b */
    private double[] f20073b;

    /* renamed from: c */
    private int f20074c;

    C3170do() {
        this(new double[10], 0);
    }

    private C3170do(double[] dArr, int i) {
        this.f20073b = dArr;
        this.f20074c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m18117o_();
        if (i2 >= i) {
            double[] dArr = this.f20073b;
            System.arraycopy(dArr, i2, dArr, i, this.f20074c - i2);
            this.f20074c -= i2 - i;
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
        if (!(obj instanceof C3170do)) {
            return super.equals(obj);
        }
        C3170do doVar = (C3170do) obj;
        if (this.f20074c != doVar.f20074c) {
            return false;
        }
        double[] dArr = doVar.f20073b;
        for (int i = 0; i < this.f20074c; i++) {
            if (Double.doubleToLongBits(this.f20073b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20074c; i2++) {
            i = (i * 31) + C3195ef.m17960a(Double.doubleToLongBits(this.f20073b[i2]));
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20074c;
    }

    /* renamed from: a */
    public final void m18043a(double d) {
        m18117o_();
        int i = this.f20074c;
        double[] dArr = this.f20073b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f20073b = dArr2;
        }
        double[] dArr3 = this.f20073b;
        int i2 = this.f20074c;
        this.f20074c = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m18117o_();
        C3195ef.m17958a(collection);
        if (!(collection instanceof C3170do)) {
            return super.addAll(collection);
        }
        C3170do doVar = (C3170do) collection;
        int i = doVar.f20074c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20074c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.f20073b;
            if (i3 > dArr.length) {
                this.f20073b = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(doVar.f20073b, 0, this.f20073b, this.f20074c, doVar.f20074c);
            this.f20074c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m18117o_();
        for (int i = 0; i < this.f20074c; i++) {
            if (obj.equals(Double.valueOf(this.f20073b[i]))) {
                double[] dArr = this.f20073b;
                System.arraycopy(dArr, i + 1, dArr, i, (this.f20074c - i) - 1);
                this.f20074c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m18042b(int i) {
        if (i < 0 || i >= this.f20074c) {
            throw new IndexOutOfBoundsException(m18041c(i));
        }
    }

    /* renamed from: c */
    private final String m18041c(int i) {
        int i2 = this.f20074c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        m18117o_();
        m18042b(i);
        double[] dArr = this.f20073b;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m18117o_();
        m18042b(i);
        double[] dArr = this.f20073b;
        double d = dArr[i];
        if (i < this.f20074c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f20074c--;
        this.modCount++;
        return Double.valueOf(d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        m18117o_();
        if (i < 0 || i > (i2 = this.f20074c)) {
            throw new IndexOutOfBoundsException(m18041c(i));
        }
        double[] dArr = this.f20073b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f20073b, i, dArr2, i + 1, this.f20074c - i);
            this.f20073b = dArr2;
        }
        this.f20073b[i] = doubleValue;
        this.f20074c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m18043a(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3201el<Double> mo17831a(int i) {
        if (i >= this.f20074c) {
            return new C3170do(Arrays.copyOf(this.f20073b, i), this.f20074c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m18042b(i);
        return Double.valueOf(this.f20073b[i]);
    }

    static {
        C3170do doVar = new C3170do(new double[0], 0);
        f20072a = doVar;
        doVar.mo17944b();
    }
}
