package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21583a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21584b;

    public zzgn(zzgc zzgcVar, zzn zznVar) {
        this.f21584b = zzgcVar;
        this.f21583a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21584b.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21584b.f21550a;
        zzkpVar2.m22116a(this.f21583a);
    }
}
