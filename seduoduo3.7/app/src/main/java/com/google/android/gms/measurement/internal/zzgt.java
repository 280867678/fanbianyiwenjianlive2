package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgt implements Callable<List<zzky>> {

    /* renamed from: a */
    public final /* synthetic */ zzn f21599a;

    /* renamed from: b */
    public final /* synthetic */ zzgc f21600b;

    public zzgt(zzgc zzgcVar, zzn zznVar) {
        this.f21600b = zzgcVar;
        this.f21599a = zznVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzky> call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21600b.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21600b.f21550a;
        return zzkpVar2.m22080n().m22813a(this.f21599a.f21968a);
    }
}
