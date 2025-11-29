package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zziu extends zzgg<Long> implements zzie, zzjs, RandomAccess {

    /* renamed from: b */
    public static final zziu f20703b;

    /* renamed from: c */
    public long[] f20704c;

    /* renamed from: d */
    public int f20705d;

    static {
        zziu zziuVar = new zziu(new long[0], 0);
        f20703b = zziuVar;
        zziuVar.mo23526c();
    }

    public zziu() {
        this(new long[10], 0);
    }

    /* renamed from: e */
    public static zziu m23495e() {
        return f20703b;
    }

    /* renamed from: a */
    public final void m23499a(long j) {
        m23809a();
        int i = this.f20705d;
        long[] jArr = this.f20704c;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f20704c = jArr2;
        }
        long[] jArr3 = this.f20704c;
        int i2 = this.f20705d;
        this.f20705d = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        m23809a();
        if (i < 0 || i > (i2 = this.f20705d)) {
            throw new IndexOutOfBoundsException(m23494e(i));
        }
        long[] jArr = this.f20704c;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f20704c, i, jArr2, i + 1, this.f20705d - i);
            this.f20704c = jArr2;
        }
        this.f20704c[i] = longValue;
        this.f20705d++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m23809a();
        zzhx.m23543a(collection);
        if (!(collection instanceof zziu)) {
            return super.addAll(collection);
        }
        zziu zziuVar = (zziu) collection;
        int i = zziuVar.f20705d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20705d;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.f20704c;
            if (i3 > jArr.length) {
                this.f20704c = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(zziuVar.f20704c, 0, this.f20704c, this.f20705d, zziuVar.f20705d);
            this.f20705d = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    /* renamed from: b */
    public final long mo23498b(int i) {
        m23496d(i);
        return this.f20704c[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzie
    /* renamed from: c */
    public final zzie mo23404a(int i) {
        if (i >= this.f20705d) {
            return new zziu(Arrays.copyOf(this.f20704c, i), this.f20705d);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m23496d(int i) {
        if (i < 0 || i >= this.f20705d) {
            throw new IndexOutOfBoundsException(m23494e(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zziu)) {
            return super.equals(obj);
        }
        zziu zziuVar = (zziu) obj;
        if (this.f20705d != zziuVar.f20705d) {
            return false;
        }
        long[] jArr = zziuVar.f20704c;
        for (int i = 0; i < this.f20705d; i++) {
            if (this.f20704c[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(mo23498b(i));
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20705d; i2++) {
            i = (i * 31) + zzhx.m23545a(this.f20704c[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f20704c[i] == longValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m23809a();
        for (int i = 0; i < this.f20705d; i++) {
            if (obj.equals(Long.valueOf(this.f20704c[i]))) {
                long[] jArr = this.f20704c;
                System.arraycopy(jArr, i + 1, jArr, i, (this.f20705d - i) - 1);
                this.f20705d--;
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
            long[] jArr = this.f20704c;
            System.arraycopy(jArr, i2, jArr, i, this.f20705d - i2);
            this.f20705d -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        m23809a();
        m23496d(i);
        long[] jArr = this.f20704c;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20705d;
    }

    public zziu(long[] jArr, int i) {
        this.f20704c = jArr;
        this.f20705d = i;
    }

    /* renamed from: e */
    public final String m23494e(int i) {
        int i2 = this.f20705d;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m23809a();
        m23496d(i);
        long[] jArr = this.f20704c;
        long j = jArr[i];
        if (i < this.f20705d - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f20705d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m23499a(((Long) obj).longValue());
        return true;
    }
}
