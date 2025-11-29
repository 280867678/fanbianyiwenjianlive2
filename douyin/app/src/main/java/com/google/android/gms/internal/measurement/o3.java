package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class o3 extends p2<Double> implements l4<Double>, y5, RandomAccess {
    private static final o3 r0;
    private double[] p0;
    private int q0;

    static {
        o3 o3Var = new o3(new double[0], 0);
        r0 = o3Var;
        o3Var.Q();
    }

    o3() {
        this(new double[10], 0);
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

    public final void a(double d2) {
        a();
        int i = this.q0;
        double[] dArr = this.p0;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.p0 = dArr2;
        }
        double[] dArr3 = this.p0;
        int i2 = this.q0;
        this.q0 = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        double[] dArr = this.p0;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.p0, i, dArr2, i + 1, this.q0 - i);
            this.p0 = dArr2;
        }
        this.p0[i] = doubleValue;
        this.q0++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        f4.a(collection);
        if (!(collection instanceof o3)) {
            return super.addAll(collection);
        }
        o3 o3Var = (o3) collection;
        int i = o3Var.q0;
        if (i == 0) {
            return false;
        }
        int i2 = this.q0;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.p0;
            if (i3 > dArr.length) {
                this.p0 = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(o3Var.p0, 0, this.p0, this.q0, o3Var.q0);
            this.q0 = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return super.equals(obj);
        }
        o3 o3Var = (o3) obj;
        if (this.q0 != o3Var.q0) {
            return false;
        }
        double[] dArr = o3Var.p0;
        for (int i = 0; i < this.q0; i++) {
            if (Double.doubleToLongBits(this.p0[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Double.valueOf(this.p0[i]);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q0; i2++) {
            i = (i * 31) + f4.a(Double.doubleToLongBits(this.p0[i2]));
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.q0; i++) {
            if (obj.equals(Double.valueOf(this.p0[i]))) {
                double[] dArr = this.p0;
                System.arraycopy(dArr, i + 1, dArr, i, (this.q0 - i) - 1);
                this.q0--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 >= i) {
            double[] dArr = this.p0;
            System.arraycopy(dArr, i2, dArr, i, this.q0 - i2);
            this.q0 -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        a();
        h(i);
        double[] dArr = this.p0;
        double d2 = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final /* synthetic */ l4<Double> zza(int i) {
        if (i >= this.q0) {
            return new o3(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    private o3(double[] dArr, int i) {
        this.p0 = dArr;
        this.q0 = i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        a();
        h(i);
        double[] dArr = this.p0;
        double d2 = dArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d2);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Double) obj).doubleValue());
        return true;
    }
}
