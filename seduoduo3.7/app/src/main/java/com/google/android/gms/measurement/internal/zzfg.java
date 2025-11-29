package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21421a;

    /* renamed from: b */
    public final /* synthetic */ zzfh f21422b;

    public zzfg(zzfh zzfhVar, boolean z) {
        this.f21422b = zzfhVar;
        this.f21421a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkpVar = this.f21422b.f21423a;
        zzkpVar.m22106a(this.f21421a);
    }
}
