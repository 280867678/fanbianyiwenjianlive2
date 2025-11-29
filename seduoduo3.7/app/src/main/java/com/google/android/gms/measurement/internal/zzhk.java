package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhk implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21648a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21649b;

    public zzhk(zzhe zzheVar, long j) {
        this.f21649b = zzheVar;
        this.f21648a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21649b.m22338k().f21445r.m22459a(this.f21648a);
        this.f21649b.mo22086h().m22569z().m22566a("Session timeout duration set", Long.valueOf(this.f21648a));
    }
}
