package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fp */
/* loaded from: classes.dex */
final class RunnableC3999fp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f23038a;

    /* renamed from: b */
    private final /* synthetic */ zzm f23039b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3991fh f23040c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3999fp(BinderC3991fh fhVar, zzan zzanVar, zzm zzmVar) {
        this.f23040c = fhVar;
        this.f23038a = zzanVar;
        this.f23039b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        zzan b = this.f23040c.m18809b(this.f23038a, this.f23039b);
        jlVar = this.f23040c.f23012a;
        jlVar.m18554o();
        jlVar2 = this.f23040c.f23012a;
        jlVar2.m18588a(b, this.f23039b);
    }
}
