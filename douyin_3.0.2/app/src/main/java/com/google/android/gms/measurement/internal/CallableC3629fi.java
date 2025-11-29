package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fi */
/* loaded from: classes.dex */
final class CallableC3629fi implements Callable<List<C3749jt>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f20989a;

    /* renamed from: b */
    private final /* synthetic */ String f20990b;

    /* renamed from: c */
    private final /* synthetic */ String f20991c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3628fh f20992d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3629fi(BinderC3628fh fhVar, zzm zzmVar, String str, String str2) {
        this.f20992d = fhVar;
        this.f20989a = zzmVar;
        this.f20990b = str;
        this.f20991c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C3749jt> call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f20992d.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f20992d.f20986a;
        return jlVar2.m15977e().m16530a(this.f20989a.f21520a, this.f20990b, this.f20991c);
    }
}
