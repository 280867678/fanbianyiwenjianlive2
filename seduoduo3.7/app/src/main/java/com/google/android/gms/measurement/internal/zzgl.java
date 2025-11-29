package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgl implements Callable<List<zzw>> {

    /* renamed from: a */
    public final /* synthetic */ zzn f21577a;

    /* renamed from: b */
    public final /* synthetic */ String f21578b;

    /* renamed from: c */
    public final /* synthetic */ String f21579c;

    /* renamed from: d */
    public final /* synthetic */ zzgc f21580d;

    public zzgl(zzgc zzgcVar, zzn zznVar, String str, String str2) {
        this.f21580d = zzgcVar;
        this.f21577a = zznVar;
        this.f21578b = str;
        this.f21579c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzw> call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21580d.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21580d.f21550a;
        return zzkpVar2.m22080n().m22797b(this.f21577a.f21968a, this.f21578b, this.f21579c);
    }
}
