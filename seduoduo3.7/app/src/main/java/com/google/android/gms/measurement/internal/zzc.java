package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21254a;

    /* renamed from: b */
    public final /* synthetic */ long f21255b;

    /* renamed from: c */
    public final /* synthetic */ zza f21256c;

    public zzc(zza zzaVar, String str, long j) {
        this.f21256c = zzaVar;
        this.f21254a = str;
        this.f21255b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21256c.m22844c(this.f21254a, this.f21255b);
    }
}
