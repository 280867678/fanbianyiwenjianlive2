package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fj */
/* loaded from: classes.dex */
final class RunnableC3630fj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzv f20993a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3628fh f20994b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3630fj(BinderC3628fh fhVar, zzv zzvVar) {
        this.f20994b = fhVar;
        this.f20993a = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        C3740jl jlVar3;
        jlVar = this.f20994b.f20986a;
        jlVar.m15969o();
        if (this.f20993a.f21544c.m15654a() == null) {
            jlVar3 = this.f20994b.f20986a;
            jlVar3.m15983b(this.f20993a);
            return;
        }
        jlVar2 = this.f20994b.f20986a;
        jlVar2.m15998a(this.f20993a);
    }
}
