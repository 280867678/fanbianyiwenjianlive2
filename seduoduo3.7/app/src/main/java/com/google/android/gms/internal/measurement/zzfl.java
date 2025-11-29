package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfl<E> extends zzew<E> {

    /* renamed from: c */
    public static final zzew<Object> f20474c = new zzfl(new Object[0], 0);

    /* renamed from: d */
    public final transient Object[] f20475d;

    /* renamed from: e */
    public final transient int f20476e;

    public zzfl(Object[] objArr, int i) {
        this.f20475d = objArr;
        this.f20476e = i;
    }

    @Override // com.google.android.gms.internal.measurement.zzew, com.google.android.gms.internal.measurement.zzex
    /* renamed from: a */
    public final int mo23823a(Object[] objArr, int i) {
        System.arraycopy(this.f20475d, 0, objArr, i, this.f20476e);
        return i + this.f20476e;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: e */
    public final Object[] mo23826e() {
        return this.f20475d;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzdw.m23898a(i, this.f20476e);
        return (E) this.f20475d[i];
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: h */
    public final int mo23825h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: i */
    public final int mo23824i() {
        return this.f20476e;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20476e;
    }
}
