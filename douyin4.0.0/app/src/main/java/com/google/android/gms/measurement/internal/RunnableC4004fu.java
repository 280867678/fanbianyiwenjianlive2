package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fu */
/* loaded from: classes.dex */
final class RunnableC4004fu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzv f23051a;

    /* renamed from: b */
    private final /* synthetic */ zzm f23052b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3991fh f23053c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4004fu(BinderC3991fh fhVar, zzv zzvVar, zzm zzmVar) {
        this.f23053c = fhVar;
        this.f23051a = zzvVar;
        this.f23052b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        C4103jl jlVar3;
        jlVar = this.f23053c.f23012a;
        jlVar.m18554o();
        if (this.f23051a.f23570c.m18239a() == null) {
            jlVar3 = this.f23053c.f23012a;
            jlVar3.m18567b(this.f23051a, this.f23052b);
            return;
        }
        jlVar2 = this.f23053c.f23012a;
        jlVar2.m18582a(this.f23051a, this.f23052b);
    }
}
