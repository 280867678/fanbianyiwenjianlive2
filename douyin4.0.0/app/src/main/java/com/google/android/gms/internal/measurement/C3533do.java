package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.do */
/* loaded from: classes.dex */
final class C3533do extends AbstractC3507cp<Double> implements AbstractC3564el<Double>, AbstractC3604fy, RandomAccess {

    /* renamed from: a */
    private static final C3533do f22098a;

    /* renamed from: b */
    private double[] f22099b;

    /* renamed from: c */
    private int f22100c;

    C3533do() {
        this(new double[10], 0);
    }

    private C3533do(double[] dArr, int i) {
        this.f22099b = dArr;
        this.f22100c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m20702n_();
        if (i2 >= i) {
            double[] dArr = this.f22099b;
            System.arraycopy(dArr, i2, dArr, i, this.f22100c - i2);
            this.f22100c -= i2 - i;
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
        if (!(obj instanceof C3533do)) {
            return super.equals(obj);
        }
        C3533do doVar = (C3533do) obj;
        if (this.f22100c != doVar.f22100c) {
            return false;
        }
        double[] dArr = doVar.f22099b;
        for (int i = 0; i < this.f22100c; i++) {
            if (Double.doubleToLongBits(this.f22099b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f22100c; i2++) {
            i = (i * 31) + C3558ef.m20545a(Double.doubleToLongBits(this.f22099b[i2]));
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22100c;
    }

    /* renamed from: a */
    public final void m20628a(double d) {
        m20702n_();
        int i = this.f22100c;
        double[] dArr = this.f22099b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f22099b = dArr2;
        }
        double[] dArr3 = this.f22099b;
        int i2 = this.f22100c;
        this.f22100c = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m20702n_();
        C3558ef.m20543a(collection);
        if (!(collection instanceof C3533do)) {
            return super.addAll(collection);
        }
        C3533do doVar = (C3533do) collection;
        int i = doVar.f22100c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22100c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.f22099b;
            if (i3 > dArr.length) {
                this.f22099b = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(doVar.f22099b, 0, this.f22099b, this.f22100c, doVar.f22100c);
            this.f22100c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m20702n_();
        for (int i = 0; i < this.f22100c; i++) {
            if (obj.equals(Double.valueOf(this.f22099b[i]))) {
                double[] dArr = this.f22099b;
                System.arraycopy(dArr, i + 1, dArr, i, (this.f22100c - i) - 1);
                this.f22100c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m20627b(int i) {
        if (i < 0 || i >= this.f22100c) {
            throw new IndexOutOfBoundsException(m20626c(i));
        }
    }

    /* renamed from: c */
    private final String m20626c(int i) {
        int i2 = this.f22100c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        m20702n_();
        m20627b(i);
        double[] dArr = this.f22099b;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m20702n_();
        m20627b(i);
        double[] dArr = this.f22099b;
        double d = dArr[i];
        if (i < this.f22100c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f22100c--;
        this.modCount++;
        return Double.valueOf(d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        m20702n_();
        if (i < 0 || i > (i2 = this.f22100c)) {
            throw new IndexOutOfBoundsException(m20626c(i));
        }
        double[] dArr = this.f22099b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f22099b, i, dArr2, i + 1, this.f22100c - i);
            this.f22099b = dArr2;
        }
        this.f22099b[i] = doubleValue;
        this.f22100c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m20628a(((Double) obj).doubleValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3564el<Double> mo20416a(int i) {
        if (i >= this.f22100c) {
            return new C3533do(Arrays.copyOf(this.f22099b, i), this.f22100c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m20627b(i);
        return Double.valueOf(this.f22099b[i]);
    }

    static {
        C3533do doVar = new C3533do(new double[0], 0);
        f22098a = doVar;
        doVar.mo20529b();
    }
}
