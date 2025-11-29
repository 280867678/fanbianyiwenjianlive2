package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zziw implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21777a;

    /* renamed from: b */
    public final /* synthetic */ zzkw f21778b;

    /* renamed from: c */
    public final /* synthetic */ zzn f21779c;

    /* renamed from: d */
    public final /* synthetic */ zziv f21780d;

    public zziw(zziv zzivVar, boolean z, zzkw zzkwVar, zzn zznVar) {
        this.f21780d = zzivVar;
        this.f21777a = z;
        this.f21778b = zzkwVar;
        this.f21779c = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21780d.f21771d;
        if (zzepVar == null) {
            this.f21780d.mo22086h().m22576s().m22567a("Discarding data. Failed to set user property");
            return;
        }
        this.f21780d.m22218a(zzepVar, this.f21777a ? null : this.f21778b, this.f21779c);
        this.f21780d.m22230J();
    }
}
