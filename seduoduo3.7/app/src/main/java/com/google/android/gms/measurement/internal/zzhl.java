package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhl implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21650a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21651b;

    public zzhl(zzhe zzheVar, long j) {
        this.f21651b = zzheVar;
        this.f21650a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21651b.m22338k().f21444q.m22459a(this.f21650a);
        this.f21651b.mo22086h().m22569z().m22566a("Minimum session duration set", Long.valueOf(this.f21650a));
    }
}
