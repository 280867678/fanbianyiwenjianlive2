package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkd implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21883a;

    /* renamed from: b */
    public final /* synthetic */ zzkb f21884b;

    public zzkd(zzkb zzkbVar, long j) {
        this.f21884b = zzkbVar;
        this.f21883a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21884b.m22168c(this.f21883a);
    }
}
