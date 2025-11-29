package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzkw f21591a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21592b;

    /* renamed from: c */
    public final /* synthetic */ zzgc f21593c;

    public zzgq(zzgc zzgcVar, zzkw zzkwVar, zzn zznVar) {
        this.f21593c = zzgcVar;
        this.f21591a = zzkwVar;
        this.f21592b = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkp zzkpVar3;
        zzkpVar = this.f21593c.f21550a;
        zzkpVar.m22071w();
        if (this.f21591a.m22033b() == null) {
            zzkpVar3 = this.f21593c.f21550a;
            zzkpVar3.m22100b(this.f21591a, this.f21592b);
            return;
        }
        zzkpVar2 = this.f21593c.f21550a;
        zzkpVar2.m22117a(this.f21591a, this.f21592b);
    }
}
