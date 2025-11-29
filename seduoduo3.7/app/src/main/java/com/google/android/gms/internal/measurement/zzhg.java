package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhg extends zzgg<Double> implements zzid<Double>, zzjs, RandomAccess {

    /* renamed from: b */
    public static final zzhg f20555b;

    /* renamed from: c */
    public double[] f20556c;

    /* renamed from: d */
    public int f20557d;

    static {
        zzhg zzhgVar = new zzhg(new double[0], 0);
        f20555b = zzhgVar;
        zzhgVar.mo23526c();
    }

    public zzhg() {
        this(new double[10], 0);
    }

    /* renamed from: a */
    public final void m23628a(double d) {
        m23809a();
        int i = this.f20557d;
        double[] dArr = this.f20556c;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f20556c = dArr2;
        }
        double[] dArr3 = this.f20556c;
        int i2 = this.f20557d;
        this.f20557d = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double doubleValue = ((Double) obj).doubleValue();
        m23809a();
        if (i < 0 || i > (i2 = this.f20557d)) {
            throw new IndexOutOfBoundsException(m23626c(i));
        }
        double[] dArr = this.f20556c;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f20556c, i, dArr2, i + 1, this.f20557d - i);
            this.f20556c = dArr2;
        }
        this.f20556c[i] = doubleValue;
        this.f20557d++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        m23809a();
        zzhx.m23543a(collection);
        if (!(collection instanceof zzhg)) {
            return super.addAll(collection);
        }
        zzhg zzhgVar = (zzhg) collection;
        int i = zzhgVar.f20557d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20557d;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.f20556c;
            if (i3 > dArr.length) {
                this.f20556c = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(zzhgVar.f20556c, 0, this.f20556c, this.f20557d, zzhgVar.f20557d);
            this.f20557d = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: b */
    public final void m23627b(int i) {
        if (i < 0 || i >= this.f20557d) {
            throw new IndexOutOfBoundsException(m23626c(i));
        }
    }

    /* renamed from: c */
    public final String m23626c(int i) {
        int i2 = this.f20557d;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhg)) {
            return super.equals(obj);
        }
        zzhg zzhgVar = (zzhg) obj;
        if (this.f20557d != zzhgVar.f20557d) {
            return false;
        }
        double[] dArr = zzhgVar.f20556c;
        for (int i = 0; i < this.f20557d; i++) {
            if (Double.doubleToLongBits(this.f20556c[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m23627b(i);
        return Double.valueOf(this.f20556c[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20557d; i2++) {
            i = (i * 31) + zzhx.m23545a(Double.doubleToLongBits(this.f20556c[i2]));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f20556c[i] == doubleValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m23809a();
        for (int i = 0; i < this.f20557d; i++) {
            if (obj.equals(Double.valueOf(this.f20556c[i]))) {
                double[] dArr = this.f20556c;
                System.arraycopy(dArr, i + 1, dArr, i, (this.f20557d - i) - 1);
                this.f20557d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        m23809a();
        if (i2 >= i) {
            double[] dArr = this.f20556c;
            System.arraycopy(dArr, i2, dArr, i, this.f20557d - i2);
            this.f20557d -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        m23809a();
        m23627b(i);
        double[] dArr = this.f20556c;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20557d;
    }

    public zzhg(double[] dArr, int i) {
        this.f20556c = dArr;
        this.f20557d = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m23809a();
        m23627b(i);
        double[] dArr = this.f20556c;
        double d = dArr[i];
        if (i < this.f20557d - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.f20557d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    /* renamed from: a */
    public final /* synthetic */ zzid<Double> mo23404a(int i) {
        if (i >= this.f20557d) {
            return new zzhg(Arrays.copyOf(this.f20556c, i), this.f20557d);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m23628a(((Double) obj).doubleValue());
        return true;
    }
}
