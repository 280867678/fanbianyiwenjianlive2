package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgr implements Callable<byte[]> {

    /* renamed from: a */
    public final /* synthetic */ zzar f21594a;

    /* renamed from: b */
    public final /* synthetic */ String f21595b;

    /* renamed from: c */
    public final /* synthetic */ zzgc f21596c;

    public zzgr(zzgc zzgcVar, zzar zzarVar, String str) {
        this.f21596c = zzgcVar;
        this.f21594a = zzarVar;
        this.f21595b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() throws Exception {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21596c.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21596c.f21550a;
        return zzkpVar2.m22078p().m22263a(this.f21594a, this.f21595b);
    }
}
