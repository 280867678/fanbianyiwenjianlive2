package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzka implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21875a;

    /* renamed from: b */
    public final /* synthetic */ zzkb f21876b;

    public zzka(zzkb zzkbVar, long j) {
        this.f21876b = zzkbVar;
        this.f21875a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21876b.m22171b(this.f21875a);
    }
}
