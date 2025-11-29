package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fn */
/* loaded from: classes.dex */
final class CallableC3997fn implements Callable<List<zzv>> {

    /* renamed from: a */
    private final /* synthetic */ String f23031a;

    /* renamed from: b */
    private final /* synthetic */ String f23032b;

    /* renamed from: c */
    private final /* synthetic */ String f23033c;

    /* renamed from: d */
    private final /* synthetic */ BinderC3991fh f23034d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC3997fn(BinderC3991fh fhVar, String str, String str2, String str3) {
        this.f23034d = fhVar;
        this.f23031a = str;
        this.f23032b = str2;
        this.f23033c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzv> call() throws Exception {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23034d.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23034d.f23012a;
        return jlVar2.m18562e().m19107b(this.f23031a, this.f23032b, this.f23033c);
    }
}
