package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhy implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Boolean f21694a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21695b;

    public zzhy(zzhe zzheVar, Boolean bool) {
        this.f21695b = zzheVar;
        this.f21694a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21695b.m22300a(this.f21694a, true);
    }
}
