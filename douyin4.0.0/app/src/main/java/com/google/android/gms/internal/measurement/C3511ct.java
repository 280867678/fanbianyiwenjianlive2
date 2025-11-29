package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ct */
/* loaded from: classes.dex */
final class C3511ct extends AbstractC3507cp<Boolean> implements AbstractC3564el<Boolean>, AbstractC3604fy, RandomAccess {

    /* renamed from: a */
    private static final C3511ct f22064a;

    /* renamed from: b */
    private boolean[] f22065b;

    /* renamed from: c */
    private int f22066c;

    C3511ct() {
        this(new boolean[10], 0);
    }

    private C3511ct(boolean[] zArr, int i) {
        this.f22065b = zArr;
        this.f22066c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m20702n_();
        if (i2 >= i) {
            boolean[] zArr = this.f22065b;
            System.arraycopy(zArr, i2, zArr, i, this.f22066c - i2);
            this.f22066c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3511ct)) {
            return super.equals(obj);
        }
        C3511ct ctVar = (C3511ct) obj;
        if (this.f22066c != ctVar.f22066c) {
            return false;
        }
        boolean[] zArr = ctVar.f22065b;
        for (int i = 0; i < this.f22066c; i++) {
            if (this.f22065b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f22066c; i2++) {
            i = (i * 31) + C3558ef.m20540a(this.f22065b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22066c;
    }

    /* renamed from: a */
    public final void m20681a(boolean z) {
        m20702n_();
        int i = this.f22066c;
        boolean[] zArr = this.f22065b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f22065b = zArr2;
        }
        boolean[] zArr3 = this.f22065b;
        int i2 = this.f22066c;
        this.f22066c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        m20702n_();
        C3558ef.m20543a(collection);
        if (!(collection instanceof C3511ct)) {
            return super.addAll(collection);
        }
        C3511ct ctVar = (C3511ct) collection;
        int i = ctVar.f22066c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22066c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            boolean[] zArr = this.f22065b;
            if (i3 > zArr.length) {
                this.f22065b = Arrays.copyOf(zArr, i3);
            }
            System.arraycopy(ctVar.f22065b, 0, this.f22065b, this.f22066c, ctVar.f22066c);
            this.f22066c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m20702n_();
        for (int i = 0; i < this.f22066c; i++) {
            if (obj.equals(Boolean.valueOf(this.f22065b[i]))) {
                boolean[] zArr = this.f22065b;
                System.arraycopy(zArr, i + 1, zArr, i, (this.f22066c - i) - 1);
                this.f22066c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m20680b(int i) {
        if (i < 0 || i >= this.f22066c) {
            throw new IndexOutOfBoundsException(m20679c(i));
        }
    }

    /* renamed from: c */
    private final String m20679c(int i) {
        int i2 = this.f22066c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m20702n_();
        m20680b(i);
        boolean[] zArr = this.f22065b;
        boolean z = zArr[i];
        zArr[i] = booleanValue;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m20702n_();
        m20680b(i);
        boolean[] zArr = this.f22065b;
        boolean z = zArr[i];
        if (i < this.f22066c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (i2 - i) - 1);
        }
        this.f22066c--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        m20702n_();
        if (i < 0 || i > (i2 = this.f22066c)) {
            throw new IndexOutOfBoundsException(m20679c(i));
        }
        boolean[] zArr = this.f22065b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f22065b, i, zArr2, i + 1, this.f22066c - i);
            this.f22065b = zArr2;
        }
        this.f22065b[i] = booleanValue;
        this.f22066c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m20681a(((Boolean) obj).booleanValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3564el<Boolean> mo20416a(int i) {
        if (i >= this.f22066c) {
            return new C3511ct(Arrays.copyOf(this.f22065b, i), this.f22066c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m20680b(i);
        return Boolean.valueOf(this.f22065b[i]);
    }

    static {
        C3511ct ctVar = new C3511ct(new boolean[0], 0);
        f22064a = ctVar;
        ctVar.mo20529b();
    }
}
