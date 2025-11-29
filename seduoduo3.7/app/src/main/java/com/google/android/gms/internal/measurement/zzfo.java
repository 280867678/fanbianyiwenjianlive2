package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfo extends zzew<Object> {

    /* renamed from: c */
    public final transient Object[] f20482c;

    /* renamed from: d */
    public final transient int f20483d;

    /* renamed from: e */
    public final transient int f20484e;

    public zzfo(Object[] objArr, int i, int i2) {
        this.f20482c = objArr;
        this.f20483d = i;
        this.f20484e = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzdw.m23898a(i, this.f20484e);
        return this.f20482c[(i * 2) + this.f20483d];
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20484e;
    }
}
