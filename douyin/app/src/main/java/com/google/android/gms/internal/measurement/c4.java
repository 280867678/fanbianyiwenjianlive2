package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class c4 extends p2<Float> implements l4<Float>, y5, RandomAccess {
    private static final c4 r0;
    private float[] p0;
    private int q0;

    static {
        c4 c4Var = new c4(new float[0], 0);
        r0 = c4Var;
        c4Var.Q();
    }

    c4() {
        this(new float[10], 0);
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

    public final void a(float f) {
        a();
        int i = this.q0;
        float[] fArr = this.p0;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.p0 = fArr2;
        }
        float[] fArr3 = this.p0;
        int i2 = this.q0;
        this.q0 = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        float[] fArr = this.p0;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.p0, i, fArr2, i + 1, this.q0 - i);
            this.p0 = fArr2;
        }
        this.p0[i] = floatValue;
        this.q0++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        f4.a(collection);
        if (!(collection instanceof c4)) {
            return super.addAll(collection);
        }
        c4 c4Var = (c4) collection;
        int i = c4Var.q0;
        if (i == 0) {
            return false;
        }
        int i2 = this.q0;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.p0;
            if (i3 > fArr.length) {
                this.p0 = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(c4Var.p0, 0, this.p0, this.q0, c4Var.q0);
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
        if (!(obj instanceof c4)) {
            return super.equals(obj);
        }
        c4 c4Var = (c4) obj;
        if (this.q0 != c4Var.q0) {
            return false;
        }
        float[] fArr = c4Var.p0;
        for (int i = 0; i < this.q0; i++) {
            if (Float.floatToIntBits(this.p0[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Float.valueOf(this.p0[i]);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q0; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.p0[i2]);
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.q0; i++) {
            if (obj.equals(Float.valueOf(this.p0[i]))) {
                float[] fArr = this.p0;
                System.arraycopy(fArr, i + 1, fArr, i, (this.q0 - i) - 1);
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
            float[] fArr = this.p0;
            System.arraycopy(fArr, i2, fArr, i, this.q0 - i2);
            this.q0 -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        a();
        h(i);
        float[] fArr = this.p0;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final /* synthetic */ l4<Float> zza(int i) {
        if (i >= this.q0) {
            return new c4(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    private c4(float[] fArr, int i) {
        this.p0 = fArr;
        this.q0 = i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        a();
        h(i);
        float[] fArr = this.p0;
        float f = fArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Float) obj).floatValue());
        return true;
    }
}
