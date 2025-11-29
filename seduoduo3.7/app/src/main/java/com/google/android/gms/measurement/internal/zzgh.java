package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21562a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21563b;

    /* renamed from: c */
    public final /* synthetic */ zzgc f21564c;

    public zzgh(zzgc zzgcVar, zzw zzwVar, zzn zznVar) {
        this.f21564c = zzgcVar;
        this.f21562a = zzwVar;
        this.f21563b = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkp zzkpVar3;
        zzkpVar = this.f21564c.f21550a;
        zzkpVar.m22071w();
        if (this.f21562a.f22023c.m22033b() == null) {
            zzkpVar3 = this.f21564c.f21550a;
            zzkpVar3.m22097b(this.f21562a, this.f21563b);
            return;
        }
        zzkpVar2 = this.f21564c.f21550a;
        zzkpVar2.m22113a(this.f21562a, this.f21563b);
    }
}
