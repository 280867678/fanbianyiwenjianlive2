package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zziq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21762a;

    /* renamed from: b */
    public final /* synthetic */ zzim f21763b;

    public zziq(zzim zzimVar, long j) {
        this.f21763b = zzimVar;
        this.f21762a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21763b.m22633n().m22853a(this.f21762a);
        this.f21763b.f21736e = null;
    }
}
