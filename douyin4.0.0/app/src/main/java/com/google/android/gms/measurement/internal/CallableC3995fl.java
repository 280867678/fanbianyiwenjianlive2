package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fl */
/* loaded from: classes.dex */
final class CallableC3995fl implements Callable<List<C4112jt>> {

    /* renamed from: a */
    private final /* synthetic */ String f23025a;

    /* renamed from: b */
    private final /* synthetic */ String f23026b;

    /* renamed from: c */
    private final /* synthetic */ String f23027c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3991fh f23028d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3995fl(BinderC3991fh fhVar, String str, String str2, String str3) {
        this.f23028d = fhVar;
        this.f23025a = str;
        this.f23026b = str2;
        this.f23027c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<C4112jt> call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23028d.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23028d.f23012a;
        return jlVar2.m18562e().m19115a(this.f23025a, this.f23026b, this.f23027c);
    }
}
