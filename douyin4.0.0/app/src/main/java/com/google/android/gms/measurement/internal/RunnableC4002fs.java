package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fs */
/* loaded from: classes.dex */
final class RunnableC4002fs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23047a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3991fh f23048b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4002fs(BinderC3991fh fhVar, zzm zzmVar) {
        this.f23048b = fhVar;
        this.f23047a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23048b.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23048b.f23012a;
        jlVar2.m18569b(this.f23047a);
    }
}
