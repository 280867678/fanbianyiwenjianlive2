package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhu extends zzgg<Float> implements zzid<Float>, zzjs, RandomAccess {

    /* renamed from: b */
    public static final zzhu f20642b;

    /* renamed from: c */
    public float[] f20643c;

    /* renamed from: d */
    public int f20644d;

    static {
        zzhu zzhuVar = new zzhu(new float[0], 0);
        f20642b = zzhuVar;
        zzhuVar.mo23526c();
    }

    public zzhu() {
        this(new float[10], 0);
    }

    /* renamed from: a */
    public final void m23586a(float f) {
        m23809a();
        int i = this.f20644d;
        float[] fArr = this.f20643c;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f20643c = fArr2;
        }
        float[] fArr3 = this.f20643c;
        int i2 = this.f20644d;
        this.f20644d = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        m23809a();
        if (i < 0 || i > (i2 = this.f20644d)) {
            throw new IndexOutOfBoundsException(m23584c(i));
        }
        float[] fArr = this.f20643c;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f20643c, i, fArr2, i + 1, this.f20644d - i);
            this.f20643c = fArr2;
        }
        this.f20643c[i] = floatValue;
        this.f20644d++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m23809a();
        zzhx.m23543a(collection);
        if (!(collection instanceof zzhu)) {
            return super.addAll(collection);
        }
        zzhu zzhuVar = (zzhu) collection;
        int i = zzhuVar.f20644d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20644d;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.f20643c;
            if (i3 > fArr.length) {
                this.f20643c = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(zzhuVar.f20643c, 0, this.f20643c, this.f20644d, zzhuVar.f20644d);
            this.f20644d = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: b */
    public final void m23585b(int i) {
        if (i < 0 || i >= this.f20644d) {
            throw new IndexOutOfBoundsException(m23584c(i));
        }
    }

    /* renamed from: c */
    public final String m23584c(int i) {
        int i2 = this.f20644d;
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
        if (!(obj instanceof zzhu)) {
            return super.equals(obj);
        }
        zzhu zzhuVar = (zzhu) obj;
        if (this.f20644d != zzhuVar.f20644d) {
            return false;
        }
        float[] fArr = zzhuVar.f20643c;
        for (int i = 0; i < this.f20644d; i++) {
            if (Float.floatToIntBits(this.f20643c[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m23585b(i);
        return Float.valueOf(this.f20643c[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20644d; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.f20643c[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f20643c[i] == floatValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m23809a();
        for (int i = 0; i < this.f20644d; i++) {
            if (obj.equals(Float.valueOf(this.f20643c[i]))) {
                float[] fArr = this.f20643c;
                System.arraycopy(fArr, i + 1, fArr, i, (this.f20644d - i) - 1);
                this.f20644d--;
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
            float[] fArr = this.f20643c;
            System.arraycopy(fArr, i2, fArr, i, this.f20644d - i2);
            this.f20644d -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        m23809a();
        m23585b(i);
        float[] fArr = this.f20643c;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20644d;
    }

    public zzhu(float[] fArr, int i) {
        this.f20643c = fArr;
        this.f20644d = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m23809a();
        m23585b(i);
        float[] fArr = this.f20643c;
        float f = fArr[i];
        if (i < this.f20644d - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f20644d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    /* renamed from: a */
    public final /* synthetic */ zzid<Float> mo23404a(int i) {
        if (i >= this.f20644d) {
            return new zzhu(Arrays.copyOf(this.f20643c, i), this.f20644d);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m23586a(((Float) obj).floatValue());
        return true;
    }
}
