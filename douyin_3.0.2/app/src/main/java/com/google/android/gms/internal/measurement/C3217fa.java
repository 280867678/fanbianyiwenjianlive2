package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fa */
/* loaded from: classes.dex */
public final class C3217fa extends AbstractC3144cp<Long> implements AbstractC3202em, AbstractC3241fy, RandomAccess {

    /* renamed from: a */
    private static final C3217fa f20152a;

    /* renamed from: b */
    private long[] f20153b;

    /* renamed from: c */
    private int f20154c;

    /* renamed from: d */
    public static C3217fa m17921d() {
        return f20152a;
    }

    C3217fa() {
        this(new long[10], 0);
    }

    private C3217fa(long[] jArr, int i) {
        this.f20153b = jArr;
        this.f20154c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m18117o_();
        if (i2 >= i) {
            long[] jArr = this.f20153b;
            System.arraycopy(jArr, i2, jArr, i, this.f20154c - i2);
            this.f20154c -= i2 - i;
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
        if (!(obj instanceof C3217fa)) {
            return super.equals(obj);
        }
        C3217fa faVar = (C3217fa) obj;
        if (this.f20154c != faVar.f20154c) {
            return false;
        }
        long[] jArr = faVar.f20153b;
        for (int i = 0; i < this.f20154c; i++) {
            if (this.f20153b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20154c; i2++) {
            i = (i * 31) + C3195ef.m17960a(this.f20153b[i2]);
        }
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3202em
    /* renamed from: c */
    public final AbstractC3202em mo17831a(int i) {
        if (i >= this.f20154c) {
            return new C3217fa(Arrays.copyOf(this.f20153b, i), this.f20154c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3202em
    /* renamed from: b */
    public final long mo17923b(int i) {
        m17920d(i);
        return this.f20153b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20154c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3202em
    /* renamed from: a */
    public final void mo17924a(long j) {
        m18117o_();
        int i = this.f20154c;
        long[] jArr = this.f20153b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f20153b = jArr2;
        }
        long[] jArr3 = this.f20153b;
        int i2 = this.f20154c;
        this.f20154c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m18117o_();
        C3195ef.m17958a(collection);
        if (!(collection instanceof C3217fa)) {
            return super.addAll(collection);
        }
        C3217fa faVar = (C3217fa) collection;
        int i = faVar.f20154c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20154c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.f20153b;
            if (i3 > jArr.length) {
                this.f20153b = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(faVar.f20153b, 0, this.f20153b, this.f20154c, faVar.f20154c);
            this.f20154c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m18117o_();
        for (int i = 0; i < this.f20154c; i++) {
            if (obj.equals(Long.valueOf(this.f20153b[i]))) {
                long[] jArr = this.f20153b;
                System.arraycopy(jArr, i + 1, jArr, i, (this.f20154c - i) - 1);
                this.f20154c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private final void m17920d(int i) {
        if (i < 0 || i >= this.f20154c) {
            throw new IndexOutOfBoundsException(m17919e(i));
        }
    }

    /* renamed from: e */
    private final String m17919e(int i) {
        int i2 = this.f20154c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        m18117o_();
        m17920d(i);
        long[] jArr = this.f20153b;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m18117o_();
        m17920d(i);
        long[] jArr = this.f20153b;
        long j = jArr[i];
        if (i < this.f20154c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.f20154c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long longValue = ((Long) obj).longValue();
        m18117o_();
        if (i < 0 || i > (i2 = this.f20154c)) {
            throw new IndexOutOfBoundsException(m17919e(i));
        }
        long[] jArr = this.f20153b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f20153b, i, jArr2, i + 1, this.f20154c - i);
            this.f20153b = jArr2;
        }
        this.f20153b[i] = longValue;
        this.f20154c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        mo17924a(((Long) obj).longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(mo17923b(i));
    }

    static {
        C3217fa faVar = new C3217fa(new long[0], 0);
        f20152a = faVar;
        faVar.mo17944b();
    }
}
