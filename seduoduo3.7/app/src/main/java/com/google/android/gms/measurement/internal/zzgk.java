package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgk implements Callable<List<zzw>> {

    /* renamed from: a */
    public final /* synthetic */ String f21573a;

    /* renamed from: b */
    public final /* synthetic */ String f21574b;

    /* renamed from: c */
    public final /* synthetic */ String f21575c;

    /* renamed from: d */
    public final /* synthetic */ zzgc f21576d;

    public zzgk(zzgc zzgcVar, String str, String str2, String str3) {
        this.f21576d = zzgcVar;
        this.f21573a = str;
        this.f21574b = str2;
        this.f21575c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzw> call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21576d.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21576d.f21550a;
        return zzkpVar2.m22080n().m22797b(this.f21573a, this.f21574b, this.f21575c);
    }
}
