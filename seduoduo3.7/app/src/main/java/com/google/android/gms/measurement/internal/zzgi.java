package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgi implements Callable<List<zzky>> {

    /* renamed from: a */
    public final /* synthetic */ String f21565a;

    /* renamed from: b */
    public final /* synthetic */ String f21566b;

    /* renamed from: c */
    public final /* synthetic */ String f21567c;

    /* renamed from: d */
    public final /* synthetic */ zzgc f21568d;

    public zzgi(zzgc zzgcVar, String str, String str2, String str3) {
        this.f21568d = zzgcVar;
        this.f21565a = str;
        this.f21566b = str2;
        this.f21567c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzky> call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21568d.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21568d.f21550a;
        return zzkpVar2.m22080n().m22805a(this.f21565a, this.f21566b, this.f21567c);
    }
}
