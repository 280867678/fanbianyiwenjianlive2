package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fl */
/* loaded from: classes.dex */
final class CallableC3632fl implements Callable<List<C3749jt>> {

    /* renamed from: a */
    private final /* synthetic */ String f20999a;

    /* renamed from: b */
    private final /* synthetic */ String f21000b;

    /* renamed from: c */
    private final /* synthetic */ String f21001c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3628fh f21002d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3632fl(BinderC3628fh fhVar, String str, String str2, String str3) {
        this.f21002d = fhVar;
        this.f20999a = str;
        this.f21000b = str2;
        this.f21001c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C3749jt> call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21002d.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21002d.f20986a;
        return jlVar2.m15977e().m16530a(this.f20999a, this.f21000b, this.f21001c);
    }
}
