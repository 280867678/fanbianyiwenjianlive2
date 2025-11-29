package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21225a;

    /* renamed from: b */
    public final /* synthetic */ long f21226b;

    /* renamed from: c */
    public final /* synthetic */ zza f21227c;

    public zzb(zza zzaVar, String str, long j) {
        this.f21227c = zzaVar;
        this.f21225a = str;
        this.f21226b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21227c.m22843d(this.f21225a, this.f21226b);
    }
}
