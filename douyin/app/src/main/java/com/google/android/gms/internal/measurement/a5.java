package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class a5 extends p2<Long> implements m4, y5, RandomAccess {
    private static final a5 r0;
    private long[] p0;
    private int q0;

    static {
        a5 a5Var = new a5(new long[0], 0);
        r0 = a5Var;
        a5Var.Q();
    }

    a5() {
        this(new long[10], 0);
    }

    private final void a(int i) {
        if (i < 0 || i >= this.q0) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    public static a5 b() {
        return r0;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.q0)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        long[] jArr = this.p0;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.p0, i, jArr2, i + 1, this.q0 - i);
            this.p0 = jArr2;
        }
        this.p0[i] = longValue;
        this.q0++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        a();
        f4.a(collection);
        if (!(collection instanceof a5)) {
            return super.addAll(collection);
        }
        a5 a5Var = (a5) collection;
        int i = a5Var.q0;
        if (i == 0) {
            return false;
        }
        int i2 = this.q0;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.p0;
            if (i3 > jArr.length) {
                this.p0 = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(a5Var.p0, 0, this.p0, this.q0, a5Var.q0);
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
        if (!(obj instanceof a5)) {
            return super.equals(obj);
        }
        a5 a5Var = (a5) obj;
        if (this.q0 != a5Var.q0) {
            return false;
        }
        long[] jArr = a5Var.p0;
        for (int i = 0; i < this.q0; i++) {
            if (this.p0[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(h(i));
    }

    @Override // com.google.android.gms.internal.measurement.m4
    public final long h(int i) {
        a(i);
        return this.p0[i];
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.q0; i2++) {
            i = (i * 31) + f4.a(this.p0[i2]);
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.m4
    /* renamed from: i */
    public final m4 zza(int i) {
        if (i >= this.q0) {
            return new a5(Arrays.copyOf(this.p0, i), this.q0);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.m4
    public final void m(long j) {
        a();
        int i = this.q0;
        long[] jArr = this.p0;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.p0 = jArr2;
        }
        long[] jArr3 = this.p0;
        int i2 = this.q0;
        this.q0 = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        a();
        for (int i = 0; i < this.q0; i++) {
            if (obj.equals(Long.valueOf(this.p0[i]))) {
                long[] jArr = this.p0;
                System.arraycopy(jArr, i + 1, jArr, i, (this.q0 - i) - 1);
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
            long[] jArr = this.p0;
            System.arraycopy(jArr, i2, jArr, i, this.q0 - i2);
            this.q0 -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        a();
        a(i);
        long[] jArr = this.p0;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.q0;
    }

    private a5(long[] jArr, int i) {
        this.p0 = jArr;
        this.q0 = i;
    }

    private final String b(int i) {
        int i2 = this.q0;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        a();
        a(i);
        long[] jArr = this.p0;
        long j = jArr[i];
        if (i < this.q0 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.q0--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.p2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m(((Long) obj).longValue());
        return true;
    }
}
