package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fm */
/* loaded from: classes.dex */
final class RunnableC3996fm implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23029a;

    /* renamed from: b */
    private final /* synthetic */ BinderC3991fh f23030b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3996fm(BinderC3991fh fhVar, zzm zzmVar) {
        this.f23030b = fhVar;
        this.f23029a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        jlVar = this.f23030b.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23030b.f23012a;
        jlVar2.m18585a(this.f23029a);
    }
}
