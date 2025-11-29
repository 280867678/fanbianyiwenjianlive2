package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzey extends zzew<E> {

    /* renamed from: c */
    public final transient int f20452c;

    /* renamed from: d */
    public final transient int f20453d;

    /* renamed from: e */
    public final /* synthetic */ zzew f20454e;

    public zzey(zzew zzewVar, int i, int i2) {
        this.f20454e = zzewVar;
        this.f20452c = i;
        this.f20453d = i2;
    }

    @Override // com.google.android.gms.internal.measurement.zzew
    /* renamed from: a */
    public final zzew<E> subList(int i, int i2) {
        zzdw.m23897a(i, i2, this.f20453d);
        zzew zzewVar = this.f20454e;
        int i3 = this.f20452c;
        return (zzew) zzewVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: e */
    public final Object[] mo23826e() {
        return this.f20454e.mo23826e();
    }

    @Override // java.util.List
    public final E get(int i) {
        zzdw.m23898a(i, this.f20453d);
        return this.f20454e.get(i + this.f20452c);
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: h */
    public final int mo23825h() {
        return this.f20454e.mo23825h() + this.f20452c;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: i */
    public final int mo23824i() {
        return this.f20454e.mo23825h() + this.f20452c + this.f20453d;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20453d;
    }
}
