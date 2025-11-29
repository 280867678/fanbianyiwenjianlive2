package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fg */
/* loaded from: classes.dex */
final class RunnableC3990fg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23010a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3991fh f23011b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3990fg(BinderC3991fh fhVar, zzm zzmVar) {
        this.f23011b = fhVar;
        this.f23010a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23011b.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23011b.f23012a;
        zzm zzmVar = this.f23010a;
        jlVar2.mo18275D_().mo18251j();
        jlVar2.m18556k();
        C3156aa.m21633a(zzmVar.f23546a);
        jlVar2.m18565c(zzmVar);
    }
}
