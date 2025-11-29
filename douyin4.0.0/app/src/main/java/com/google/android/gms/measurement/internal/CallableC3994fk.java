package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fk */
/* loaded from: classes.dex */
final class CallableC3994fk implements Callable<List<zzv>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f23021a;

    /* renamed from: b */
    private final /* synthetic */ String f23022b;

    /* renamed from: c */
    private final /* synthetic */ String f23023c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3991fh f23024d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3994fk(BinderC3991fh fhVar, zzm zzmVar, String str, String str2) {
        this.f23024d = fhVar;
        this.f23021a = zzmVar;
        this.f23022b = str;
        this.f23023c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23024d.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23024d.f23012a;
        return jlVar2.m18562e().m19107b(this.f23021a.f23546a, this.f23022b, this.f23023c);
    }
}
