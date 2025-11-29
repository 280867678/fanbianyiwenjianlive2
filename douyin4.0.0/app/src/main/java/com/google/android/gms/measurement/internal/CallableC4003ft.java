package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ft */
/* loaded from: classes.dex */
final class CallableC4003ft implements Callable<List<C4112jt>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f23049a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3991fh f23050b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC4003ft(BinderC3991fh fhVar, zzm zzmVar) {
        this.f23050b = fhVar;
        this.f23049a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C4112jt> call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23050b.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23050b.f23012a;
        return jlVar2.m18562e().m19122a(this.f23049a.f23546a);
    }
}
