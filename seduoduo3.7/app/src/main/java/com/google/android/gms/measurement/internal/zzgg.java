package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21560a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21561b;

    public zzgg(zzgc zzgcVar, zzw zzwVar) {
        this.f21561b = zzgcVar;
        this.f21560a = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkp zzkpVar3;
        zzkpVar = this.f21561b.f21550a;
        zzkpVar.m22071w();
        if (this.f21560a.f22023c.m22033b() == null) {
            zzkpVar3 = this.f21561b.f21550a;
            zzkpVar3.m22098b(this.f21560a);
            return;
        }
        zzkpVar2 = this.f21561b.f21550a;
        zzkpVar2.m22114a(this.f21560a);
    }
}
