package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fq */
/* loaded from: classes.dex */
final class RunnableC3637fq implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzkj f21015a;

    /* renamed from: b */
    private final /* synthetic */ zzm f21016b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3628fh f21017c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3637fq(BinderC3628fh fhVar, zzkj zzkjVar, zzm zzmVar) {
        this.f21017c = fhVar;
        this.f21015a = zzkjVar;
        this.f21016b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        C3740jl jlVar3;
        jlVar = this.f21017c.f20986a;
        jlVar.m15969o();
        if (this.f21015a.m15654a() == null) {
            jlVar3 = this.f21017c.f20986a;
            jlVar3.m15985b(this.f21015a, this.f21016b);
            return;
        }
        jlVar2 = this.f21017c.f20986a;
        jlVar2.m16001a(this.f21015a, this.f21016b);
    }
}
