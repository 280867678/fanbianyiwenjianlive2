package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ft */
/* loaded from: classes.dex */
final class CallableC3640ft implements Callable<List<C3749jt>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f21023a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3628fh f21024b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3640ft(BinderC3628fh fhVar, zzm zzmVar) {
        this.f21024b = fhVar;
        this.f21023a = zzmVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C3749jt> call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21024b.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21024b.f20986a;
        return jlVar2.m15977e().m16537a(this.f21023a.f21520a);
    }
}
