package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fp */
/* loaded from: classes.dex */
final class RunnableC3636fp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f21012a;

    /* renamed from: b */
    private final /* synthetic */ zzm f21013b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3628fh f21014c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3636fp(BinderC3628fh fhVar, zzan zzanVar, zzm zzmVar) {
        this.f21014c = fhVar;
        this.f21012a = zzanVar;
        this.f21013b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        zzan b = this.f21014c.m16224b(this.f21012a, this.f21013b);
        jlVar = this.f21014c.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21014c.f20986a;
        jlVar2.m16003a(b, this.f21013b);
    }
}
