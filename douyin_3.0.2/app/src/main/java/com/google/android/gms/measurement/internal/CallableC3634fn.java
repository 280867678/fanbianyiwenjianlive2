package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fn */
/* loaded from: classes.dex */
final class CallableC3634fn implements Callable<List<zzv>> {

    /* renamed from: a */
    private final /* synthetic */ String f21005a;

    /* renamed from: b */
    private final /* synthetic */ String f21006b;

    /* renamed from: c */
    private final /* synthetic */ String f21007c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3628fh f21008d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3634fn(BinderC3628fh fhVar, String str, String str2, String str3) {
        this.f21008d = fhVar;
        this.f21005a = str;
        this.f21006b = str2;
        this.f21007c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21008d.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21008d.f20986a;
        return jlVar2.m15977e().m16522b(this.f21005a, this.f21006b, this.f21007c);
    }
}
