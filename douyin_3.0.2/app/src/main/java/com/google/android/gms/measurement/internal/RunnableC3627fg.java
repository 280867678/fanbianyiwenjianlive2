package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fg */
/* loaded from: classes.dex */
final class RunnableC3627fg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f20984a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3628fh f20985b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3627fg(BinderC3628fh fhVar, zzm zzmVar) {
        this.f20985b = fhVar;
        this.f20984a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f20985b.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f20985b.f20986a;
        zzm zzmVar = this.f20984a;
        jlVar2.mo15689E_().mo15665j();
        jlVar2.m15971k();
        C2793aa.m19048a(zzmVar.f21520a);
        jlVar2.m15980c(zzmVar);
    }
}
