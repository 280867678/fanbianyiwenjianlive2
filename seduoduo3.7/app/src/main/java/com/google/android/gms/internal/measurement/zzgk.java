package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgk extends zzgg<Boolean> implements zzid<Boolean>, zzjs, RandomAccess {

    /* renamed from: b */
    public static final zzgk f20508b;

    /* renamed from: c */
    public boolean[] f20509c;

    /* renamed from: d */
    public int f20510d;

    static {
        zzgk zzgkVar = new zzgk(new boolean[0], 0);
        f20508b = zzgkVar;
        zzgkVar.mo23526c();
    }

    public zzgk() {
        this(new boolean[10], 0);
    }

    /* renamed from: a */
    public final void m23788a(boolean z) {
        m23809a();
        int i = this.f20510d;
        boolean[] zArr = this.f20509c;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f20509c = zArr2;
        }
        boolean[] zArr3 = this.f20509c;
        int i2 = this.f20510d;
        this.f20510d = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m23809a();
        if (i < 0 || i > (i2 = this.f20510d)) {
            throw new IndexOutOfBoundsException(m23786c(i));
        }
        boolean[] zArr = this.f20509c;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f20509c, i, zArr2, i + 1, this.f20510d - i);
            this.f20509c = zArr2;
        }
        this.f20509c[i] = booleanValue;
        this.f20510d++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m23809a();
        zzhx.m23543a(collection);
        if (!(collection instanceof zzgk)) {
            return super.addAll(collection);
        }
        zzgk zzgkVar = (zzgk) collection;
        int i = zzgkVar.f20510d;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20510d;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.f20509c;
            if (i3 > zArr.length) {
                this.f20509c = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(zzgkVar.f20509c, 0, this.f20509c, this.f20510d, zzgkVar.f20510d);
            this.f20510d = i3;
            ((AbstractList) this).modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: b */
    public final void m23787b(int i) {
        if (i < 0 || i >= this.f20510d) {
            throw new IndexOutOfBoundsException(m23786c(i));
        }
    }

    /* renamed from: c */
    public final String m23786c(int i) {
        int i2 = this.f20510d;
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
        if (!(obj instanceof zzgk)) {
            return super.equals(obj);
        }
        zzgk zzgkVar = (zzgk) obj;
        if (this.f20510d != zzgkVar.f20510d) {
            return false;
        }
        boolean[] zArr = zzgkVar.f20509c;
        for (int i = 0; i < this.f20510d; i++) {
            if (this.f20509c[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m23787b(i);
        return Boolean.valueOf(this.f20509c[i]);
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20510d; i2++) {
            i = (i * 31) + zzhx.m23540a(this.f20509c[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f20509c[i] == booleanValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m23809a();
        for (int i = 0; i < this.f20510d; i++) {
            if (obj.equals(Boolean.valueOf(this.f20509c[i]))) {
                boolean[] zArr = this.f20509c;
                System.arraycopy(zArr, i + 1, zArr, i, (this.f20510d - i) - 1);
                this.f20510d--;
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
            boolean[] zArr = this.f20509c;
            System.arraycopy(zArr, i2, zArr, i, this.f20510d - i2);
            this.f20510d -= i2 - i;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m23809a();
        m23787b(i);
        boolean[] zArr = this.f20509c;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20510d;
    }

    public zzgk(boolean[] zArr, int i) {
        this.f20509c = zArr;
        this.f20510d = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m23809a();
        m23787b(i);
        boolean[] zArr = this.f20509c;
        boolean z = zArr[i];
        if (i < this.f20510d - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f20510d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.zzid
    /* renamed from: a */
    public final /* synthetic */ zzid<Boolean> mo23404a(int i) {
        if (i >= this.f20510d) {
            return new zzgk(Arrays.copyOf(this.f20509c, i), this.f20510d);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzgg, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m23788a(((Boolean) obj).booleanValue());
        return true;
    }
}
