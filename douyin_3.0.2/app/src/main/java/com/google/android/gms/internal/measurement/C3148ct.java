package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ct */
/* loaded from: classes.dex */
final class C3148ct extends AbstractC3144cp<Boolean> implements AbstractC3201el<Boolean>, AbstractC3241fy, RandomAccess {

    /* renamed from: a */
    private static final C3148ct f20038a;

    /* renamed from: b */
    private boolean[] f20039b;

    /* renamed from: c */
    private int f20040c;

    C3148ct() {
        this(new boolean[10], 0);
    }

    private C3148ct(boolean[] zArr, int i) {
        this.f20039b = zArr;
        this.f20040c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m18117o_();
        if (i2 >= i) {
            boolean[] zArr = this.f20039b;
            System.arraycopy(zArr, i2, zArr, i, this.f20040c - i2);
            this.f20040c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3148ct)) {
            return super.equals(obj);
        }
        C3148ct ctVar = (C3148ct) obj;
        if (this.f20040c != ctVar.f20040c) {
            return false;
        }
        boolean[] zArr = ctVar.f20039b;
        for (int i = 0; i < this.f20040c; i++) {
            if (this.f20039b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20040c; i2++) {
            i = (i * 31) + C3195ef.m17955a(this.f20039b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20040c;
    }

    /* renamed from: a */
    public final void m18096a(boolean z) {
        m18117o_();
        int i = this.f20040c;
        boolean[] zArr = this.f20039b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f20039b = zArr2;
        }
        boolean[] zArr3 = this.f20039b;
        int i2 = this.f20040c;
        this.f20040c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m18117o_();
        C3195ef.m17958a(collection);
        if (!(collection instanceof C3148ct)) {
            return super.addAll(collection);
        }
        C3148ct ctVar = (C3148ct) collection;
        int i = ctVar.f20040c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20040c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.f20039b;
            if (i3 > zArr.length) {
                this.f20039b = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(ctVar.f20039b, 0, this.f20039b, this.f20040c, ctVar.f20040c);
            this.f20040c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m18117o_();
        for (int i = 0; i < this.f20040c; i++) {
            if (obj.equals(Boolean.valueOf(this.f20039b[i]))) {
                boolean[] zArr = this.f20039b;
                System.arraycopy(zArr, i + 1, zArr, i, (this.f20040c - i) - 1);
                this.f20040c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m18095b(int i) {
        if (i < 0 || i >= this.f20040c) {
            throw new IndexOutOfBoundsException(m18094c(i));
        }
    }

    /* renamed from: c */
    private final String m18094c(int i) {
        int i2 = this.f20040c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m18117o_();
        m18095b(i);
        boolean[] zArr = this.f20039b;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m18117o_();
        m18095b(i);
        boolean[] zArr = this.f20039b;
        boolean z = zArr[i];
        if (i < this.f20040c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f20040c--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m18117o_();
        if (i < 0 || i > (i2 = this.f20040c)) {
            throw new IndexOutOfBoundsException(m18094c(i));
        }
        boolean[] zArr = this.f20039b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f20039b, i, zArr2, i + 1, this.f20040c - i);
            this.f20039b = zArr2;
        }
        this.f20039b[i] = booleanValue;
        this.f20040c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m18096a(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3201el<Boolean> mo17831a(int i) {
        if (i >= this.f20040c) {
            return new C3148ct(Arrays.copyOf(this.f20039b, i), this.f20040c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m18095b(i);
        return Boolean.valueOf(this.f20039b[i]);
    }

    static {
        C3148ct ctVar = new C3148ct(new boolean[0], 0);
        f20038a = ctVar;
        ctVar.mo17944b();
    }
}
