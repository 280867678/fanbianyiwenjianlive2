package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fs */
/* loaded from: classes.dex */
final class RunnableC3639fs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21021a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3628fh f21022b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3639fs(BinderC3628fh fhVar, zzm zzmVar) {
        this.f21022b = fhVar;
        this.f21021a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21022b.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21022b.f20986a;
        jlVar2.m15984b(this.f21021a);
    }
}
