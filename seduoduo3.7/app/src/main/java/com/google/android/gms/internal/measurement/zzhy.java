package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhy extends zzgg<Integer> implements zzib, zzjs, RandomAccess {

    /* renamed from: b */
    public static final zzhy f20669b;

    /* renamed from: c */
    public int[] f20670c;

    /* renamed from: d */
    public int f20671d;

    static {
        zzhy zzhyVar = new zzhy(new int[0], 0);
        f20669b = zzhyVar;
        zzhyVar.mo23526c();
    }

    public zzhy() {
        this(new int[10], 0);
    }

    /* renamed from: e */
    public static zzhy m23534e() {
        return f20669b;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        m23809a();
        if (i < 0 || i > (i2 = this.f20671d)) {
            throw new IndexOutOfBoundsException(m23532f(i));
        }
        int[] iArr = this.f20670c;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f20670c, i, iArr2, i + 1, this.f20671d - i);
            this.f20670c = iArr2;
        }
        this.f20670c[i] = intValue;
        this.f20671d++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        m23809a();
        zzhx.m23543a(collection);
        if (!(collection instanceof zzhy)) {
            return super.addAll(collection);
        }
        zzhy zzhyVar = (zzhy) collection;
        int i = zzhyVar.f20671d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20671d;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.f20670c;
            if (i3 > iArr.length) {
                this.f20670c = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(zzhyVar.f20670c, 0, this.f20670c, this.f20671d, zzhyVar.f20671d);
            this.f20671d = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.zzib
    /* renamed from: b */
    public final zzib mo23404a(int i) {
        if (i >= this.f20671d) {
            return new zzhy(Arrays.copyOf(this.f20670c, i), this.f20671d);
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public final int m23536c(int i) {
        m23533e(i);
        return this.f20670c[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m23535d(int i) {
        m23809a();
        int i2 = this.f20671d;
        int[] iArr = this.f20670c;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f20670c = iArr2;
        }
        int[] iArr3 = this.f20670c;
        int i3 = this.f20671d;
        this.f20671d = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhy)) {
            return super.equals(obj);
        }
        zzhy zzhyVar = (zzhy) obj;
        if (this.f20671d != zzhyVar.f20671d) {
            return false;
        }
        int[] iArr = zzhyVar.f20670c;
        for (int i = 0; i < this.f20671d; i++) {
            if (this.f20670c[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final String m23532f(int i) {
        int i2 = this.f20671d;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(m23536c(i));
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20671d; i2++) {
            i = (i * 31) + this.f20670c[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f20670c[i] == intValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m23809a();
        for (int i = 0; i < this.f20671d; i++) {
            if (obj.equals(Integer.valueOf(this.f20670c[i]))) {
                int[] iArr = this.f20670c;
                System.arraycopy(iArr, i + 1, iArr, i, (this.f20671d - i) - 1);
                this.f20671d--;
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
            int[] iArr = this.f20670c;
            System.arraycopy(iArr, i2, iArr, i, this.f20671d - i2);
            this.f20671d -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        m23809a();
        m23533e(i);
        int[] iArr = this.f20670c;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20671d;
    }

    public zzhy(int[] iArr, int i) {
        this.f20670c = iArr;
        this.f20671d = i;
    }

    /* renamed from: e */
    public final void m23533e(int i) {
        if (i < 0 || i >= this.f20671d) {
            throw new IndexOutOfBoundsException(m23532f(i));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m23809a();
        m23533e(i);
        int[] iArr = this.f20670c;
        int i3 = iArr[i];
        if (i < this.f20671d - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i2 - i) - 1);
        }
        this.f20671d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m23535d(((Integer) obj).intValue());
        return true;
    }
}
