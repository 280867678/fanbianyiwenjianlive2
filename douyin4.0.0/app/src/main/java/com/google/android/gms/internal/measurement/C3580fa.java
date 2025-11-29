package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fa */
/* loaded from: classes.dex */
public final class C3580fa extends AbstractC3507cp<Long> implements AbstractC3565em, AbstractC3604fy, RandomAccess {

    /* renamed from: a */
    private static final C3580fa f22178a;

    /* renamed from: b */
    private long[] f22179b;

    /* renamed from: c */
    private int f22180c;

    /* renamed from: d */
    public static C3580fa m20506d() {
        return f22178a;
    }

    C3580fa() {
        this(new long[10], 0);
    }

    private C3580fa(long[] jArr, int i) {
        this.f22179b = jArr;
        this.f22180c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m20702n_();
        if (i2 >= i) {
            long[] jArr = this.f22179b;
            System.arraycopy(jArr, i2, jArr, i, this.f22180c - i2);
            this.f22180c -= i2 - i;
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
        if (!(obj instanceof C3580fa)) {
            return super.equals(obj);
        }
        C3580fa faVar = (C3580fa) obj;
        if (this.f22180c != faVar.f22180c) {
            return false;
        }
        long[] jArr = faVar.f22179b;
        for (int i = 0; i < this.f22180c; i++) {
            if (this.f22179b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f22180c; i2++) {
            i = (i * 31) + C3558ef.m20545a(this.f22179b[i2]);
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3565em
    /* renamed from: c */
    public final AbstractC3565em mo20416a(int i) {
        if (i >= this.f22180c) {
            return new C3580fa(Arrays.copyOf(this.f22179b, i), this.f22180c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3565em
    /* renamed from: b */
    public final long mo20508b(int i) {
        m20505d(i);
        return this.f22179b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22180c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3565em
    /* renamed from: a */
    public final void mo20509a(long j) {
        m20702n_();
        int i = this.f22180c;
        long[] jArr = this.f22179b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f22179b = jArr2;
        }
        long[] jArr3 = this.f22179b;
        int i2 = this.f22180c;
        this.f22180c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m20702n_();
        C3558ef.m20543a(collection);
        if (!(collection instanceof C3580fa)) {
            return super.addAll(collection);
        }
        C3580fa faVar = (C3580fa) collection;
        int i = faVar.f22180c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22180c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.f22179b;
            if (i3 > jArr.length) {
                this.f22179b = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(faVar.f22179b, 0, this.f22179b, this.f22180c, faVar.f22180c);
            this.f22180c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m20702n_();
        for (int i = 0; i < this.f22180c; i++) {
            if (obj.equals(Long.valueOf(this.f22179b[i]))) {
                long[] jArr = this.f22179b;
                System.arraycopy(jArr, i + 1, jArr, i, (this.f22180c - i) - 1);
                this.f22180c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private final void m20505d(int i) {
        if (i < 0 || i >= this.f22180c) {
            throw new IndexOutOfBoundsException(m20504e(i));
        }
    }

    /* renamed from: e */
    private final String m20504e(int i) {
        int i2 = this.f22180c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        m20702n_();
        m20505d(i);
        long[] jArr = this.f22179b;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m20702n_();
        m20505d(i);
        long[] jArr = this.f22179b;
        long j = jArr[i];
        if (i < this.f22180c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f22180c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        m20702n_();
        if (i < 0 || i > (i2 = this.f22180c)) {
            throw new IndexOutOfBoundsException(m20504e(i));
        }
        long[] jArr = this.f22179b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f22179b, i, jArr2, i + 1, this.f22180c - i);
            this.f22179b = jArr2;
        }
        this.f22179b[i] = longValue;
        this.f22180c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        mo20509a(((Long) obj).longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(mo20508b(i));
    }

    static {
        C3580fa faVar = new C3580fa(new long[0], 0);
        f22178a = faVar;
        faVar.mo20529b();
    }
}
