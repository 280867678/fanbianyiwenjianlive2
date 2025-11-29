package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class t2 extends p2<Boolean> implements l4<Boolean>, y5, RandomAccess {
    private static final t2 r0;
    private boolean[] p0;
    private int q0;

    static {
        t2 t2Var = new t2(new boolean[0], 0);
        r0 = t2Var;
        t2Var.Q();
    }

    t2() {
        this(new boolean[10], 0);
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

    public final void a(boolean z) {
        a();
        int i = this.q0;
        boolean[] zArr = this.p0;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.p0 = zArr2;
        }
        boolean[] zArr3 = this.p0;
        int i2 = this.q0;
        this.q0 = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(i(i));
        }
        boolean[] zArr = this.p0;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.p0, i, zArr2, i + 1, this.q0 - i);
            this.p0 = zArr2;
        }
        this.p0[i] = booleanValue;
        this.q0++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        a();
        f4.a(collection);
        if (!(collection instanceof t2)) {
            return super.addAll(collection);
        }
        t2 t2Var = (t2) collection;
        int i = t2Var.q0;
        if (i == 0) {
            return false;
        }
        int i2 = this.q0;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.p0;
            if (i3 > zArr.length) {
                this.p0 = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(t2Var.p0, 0, this.p0, this.q0, t2Var.q0);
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
        if (!(obj instanceof t2)) {
            return super.equals(obj);
        }
        t2 t2Var = (t2) obj;
        if (this.q0 != t2Var.q0) {
            return false;
        }
        boolean[] zArr = t2Var.p0;
        for (int i = 0; i < this.q0; i++) {
            if (this.p0[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Boolean.valueOf(this.p0[i]);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q0; i2++) {
            i = (i * 31) + f4.a(this.p0[i2]);
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.q0; i++) {
            if (obj.equals(Boolean.valueOf(this.p0[i]))) {
                boolean[] zArr = this.p0;
                System.arraycopy(zArr, i + 1, zArr, i, (this.q0 - i) - 1);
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
            boolean[] zArr = this.p0;
            System.arraycopy(zArr, i2, zArr, i, this.q0 - i2);
            this.q0 -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        a();
        h(i);
        boolean[] zArr = this.p0;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    @Override // com.google.android.gms.internal.measurement.l4
    public final /* synthetic */ l4<Boolean> zza(int i) {
        if (i >= this.q0) {
            return new t2(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    private t2(boolean[] zArr, int i) {
        this.p0 = zArr;
        this.q0 = i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        a();
        h(i);
        boolean[] zArr = this.p0;
        boolean z = zArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Boolean) obj).booleanValue());
        return true;
    }
}
