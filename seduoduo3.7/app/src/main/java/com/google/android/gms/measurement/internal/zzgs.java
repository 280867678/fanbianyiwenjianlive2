package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgs implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21597a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21598b;

    public zzgs(zzgc zzgcVar, zzn zznVar) {
        this.f21598b = zzgcVar;
        this.f21597a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21598b.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21598b.f21550a;
        zzkpVar2.m22099b(this.f21597a);
    }
}
