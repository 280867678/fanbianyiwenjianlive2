package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgj implements Callable<List<zzky>> {

    /* renamed from: a */
    public final /* synthetic */ zzn f21569a;

    /* renamed from: b */
    public final /* synthetic */ String f21570b;

    /* renamed from: c */
    public final /* synthetic */ String f21571c;

    /* renamed from: d */
    public final /* synthetic */ zzgc f21572d;

    public zzgj(zzgc zzgcVar, zzn zznVar, String str, String str2) {
        this.f21572d = zzgcVar;
        this.f21569a = zznVar;
        this.f21570b = str;
        this.f21571c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzky> call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21572d.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21572d.f21550a;
        return zzkpVar2.m22080n().m22805a(this.f21569a.f21968a, this.f21570b, this.f21571c);
    }
}
