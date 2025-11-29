package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zze implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21309a;

    /* renamed from: b */
    public final /* synthetic */ zza f21310b;

    public zze(zza zzaVar, long j) {
        this.f21310b = zzaVar;
        this.f21309a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21310b.m22847b(this.f21309a);
    }
}
