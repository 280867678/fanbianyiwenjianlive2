package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzge implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21555a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21556b;

    public zzge(zzgc zzgcVar, zzn zznVar) {
        this.f21556b = zzgcVar;
        this.f21555a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21556b.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21556b.f21550a;
        zzn zznVar = this.f21555a;
        zzkpVar2.mo22087g().mo22342c();
        zzkpVar2.m22073u();
        Preconditions.m24851b(zznVar.f21968a);
        zzkpVar2.m22093c(zznVar);
    }
}
