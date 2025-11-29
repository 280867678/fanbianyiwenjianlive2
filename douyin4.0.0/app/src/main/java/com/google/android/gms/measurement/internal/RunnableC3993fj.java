package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fj */
/* loaded from: classes.dex */
final class RunnableC3993fj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzv f23019a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3991fh f23020b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3993fj(BinderC3991fh fhVar, zzv zzvVar) {
        this.f23020b = fhVar;
        this.f23019a = zzvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        C4103jl jlVar3;
        jlVar = this.f23020b.f23012a;
        jlVar.m18554o();
        if (this.f23019a.f23570c.m18239a() == null) {
            jlVar3 = this.f23020b.f23012a;
            jlVar3.m18568b(this.f23019a);
            return;
        }
        jlVar2 = this.f23020b.f23012a;
        jlVar2.m18583a(this.f23019a);
    }
}
