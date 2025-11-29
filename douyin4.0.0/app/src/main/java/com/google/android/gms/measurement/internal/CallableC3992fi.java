package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fi */
/* loaded from: classes.dex */
final class CallableC3992fi implements Callable<List<C4112jt>> {

    /* renamed from: a */
    private final /* synthetic */ zzm f23015a;

    /* renamed from: b */
    private final /* synthetic */ String f23016b;

    /* renamed from: c */
    private final /* synthetic */ String f23017c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3991fh f23018d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3992fi(BinderC3991fh fhVar, zzm zzmVar, String str, String str2) {
        this.f23018d = fhVar;
        this.f23015a = zzmVar;
        this.f23016b = str;
        this.f23017c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C4112jt> call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23018d.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23018d.f23012a;
        return jlVar2.m18562e().m19115a(this.f23015a.f23546a, this.f23016b, this.f23017c);
    }
}
