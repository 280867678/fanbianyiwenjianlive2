package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fr */
/* loaded from: classes.dex */
final class CallableC3638fr implements Callable<byte[]> {

    /* renamed from: a */
    private final /* synthetic */ zzan f21018a;

    /* renamed from: b */
    private final /* synthetic */ String f21019b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3628fh f21020c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3638fr(BinderC3628fh fhVar, zzan zzanVar, String str) {
        this.f21020c = fhVar;
        this.f21018a = zzanVar;
        this.f21019b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21020c.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21020c.f20986a;
        return jlVar2.m15975g().m16133a(this.f21018a, this.f21019b);
    }
}
