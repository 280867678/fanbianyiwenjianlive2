package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fm */
/* loaded from: classes.dex */
final class RunnableC3633fm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21003a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3628fh f21004b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3633fm(BinderC3628fh fhVar, zzm zzmVar) {
        this.f21004b = fhVar;
        this.f21003a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21004b.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21004b.f20986a;
        jlVar2.m16000a(this.f21003a);
    }
}
