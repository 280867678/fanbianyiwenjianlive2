package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class g4 extends p2<Integer> implements j4, y5, RandomAccess {
    private static final g4 r0;
    private int[] p0;
    private int q0;

    static {
        g4 g4Var = new g4(new int[0], 0);
        r0 = g4Var;
        g4Var.Q();
    }

    g4() {
        this(new int[10], 0);
    }

    public static g4 b() {
        return r0;
    }

    private final String c(int i) {
        int i2 = this.q0;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    public final void a(int i) {
        a();
        int i2 = this.q0;
        int[] iArr = this.p0;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.p0 = iArr2;
        }
        int[] iArr3 = this.p0;
        int i3 = this.q0;
        this.q0 = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        int[] iArr = this.p0;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.p0, i, iArr2, i + 1, this.q0 - i);
            this.p0 = iArr2;
        }
        this.p0[i] = intValue;
        this.q0++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        f4.a(collection);
        if (!(collection instanceof g4)) {
            return super.addAll(collection);
        }
        g4 g4Var = (g4) collection;
        int i = g4Var.q0;
        if (i == 0) {
            return false;
        }
        int i2 = this.q0;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.p0;
            if (i3 > iArr.length) {
                this.p0 = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(g4Var.p0, 0, this.p0, this.q0, g4Var.q0);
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
        if (!(obj instanceof g4)) {
            return super.equals(obj);
        }
        g4 g4Var = (g4) obj;
        if (this.q0 != g4Var.q0) {
            return false;
        }
        int[] iArr = g4Var.p0;
        for (int i = 0; i < this.q0; i++) {
            if (this.p0[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(i(i));
    }

    @Override // com.google.android.gms.internal.measurement.j4
    /* renamed from: h */
    public final j4 zza(int i) {
        if (i >= this.q0) {
            return new g4(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q0; i2++) {
            i = (i * 31) + this.p0[i2];
        }
        return i;
    }

    public final int i(int i) {
        b(i);
        return this.p0[i];
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.q0; i++) {
            if (obj.equals(Integer.valueOf(this.p0[i]))) {
                int[] iArr = this.p0;
                System.arraycopy(iArr, i + 1, iArr, i, (this.q0 - i) - 1);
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
            int[] iArr = this.p0;
            System.arraycopy(iArr, i2, iArr, i, this.q0 - i2);
            this.q0 -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        a();
        b(i);
        int[] iArr = this.p0;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    private g4(int[] iArr, int i) {
        this.p0 = iArr;
        this.q0 = i;
    }

    private final void b(int i) {
        if (i < 0 || i >= this.q0) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        a();
        b(i);
        int[] iArr = this.p0;
        int i3 = iArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Integer) obj).intValue());
        return true;
    }
}
