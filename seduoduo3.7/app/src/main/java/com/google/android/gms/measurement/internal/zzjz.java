package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjz implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzkp f21871a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f21872b;

    public zzjz(zzju zzjuVar, zzkp zzkpVar, Runnable runnable) {
        this.f21871a = zzkpVar;
        this.f21872b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21871a.m22071w();
        this.f21871a.m22112a(this.f21872b);
        this.f21871a.m22072v();
    }
}
