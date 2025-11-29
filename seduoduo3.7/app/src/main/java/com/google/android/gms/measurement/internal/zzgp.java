package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgp implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzar f21588a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21589b;

    /* renamed from: c */
    public final /* synthetic */ zzgc f21590c;

    public zzgp(zzgc zzgcVar, zzar zzarVar, zzn zznVar) {
        this.f21590c = zzgcVar;
        this.f21588a = zzarVar;
        this.f21589b = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzar b = this.f21590c.m22349b(this.f21588a, this.f21589b);
        zzkpVar = this.f21590c.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21590c.f21550a;
        zzkpVar2.m22123a(b, this.f21589b);
    }
}
