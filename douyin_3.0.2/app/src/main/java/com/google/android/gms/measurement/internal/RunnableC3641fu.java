package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fu */
/* loaded from: classes.dex */
final class RunnableC3641fu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzv f21025a;

    /* renamed from: b */
    private final /* synthetic */ zzm f21026b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3628fh f21027c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3641fu(BinderC3628fh fhVar, zzv zzvVar, zzm zzmVar) {
        this.f21027c = fhVar;
        this.f21025a = zzvVar;
        this.f21026b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        C3740jl jlVar3;
        jlVar = this.f21027c.f20986a;
        jlVar.m15969o();
        if (this.f21025a.f21544c.m15654a() == null) {
            jlVar3 = this.f21027c.f20986a;
            jlVar3.m15982b(this.f21025a, this.f21026b);
            return;
        }
        jlVar2 = this.f21027c.f20986a;
        jlVar2.m15997a(this.f21025a, this.f21026b);
    }
}
