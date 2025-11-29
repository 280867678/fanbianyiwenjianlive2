package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fr */
/* loaded from: classes.dex */
final class CallableC4001fr implements Callable<byte[]> {

    /* renamed from: a */
    private final /* synthetic */ zzan f23044a;

    /* renamed from: b */
    private final /* synthetic */ String f23045b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3991fh f23046c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC4001fr(BinderC3991fh fhVar, zzan zzanVar, String str) {
        this.f23046c = fhVar;
        this.f23044a = zzanVar;
        this.f23045b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ byte[] call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23046c.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23046c.f23012a;
        return jlVar2.m18560g().m18718a(this.f23044a, this.f23045b);
    }
}
