package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fq */
/* loaded from: classes.dex */
final class RunnableC4000fq implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzkj f23041a;

    /* renamed from: b */
    private final /* synthetic */ zzm f23042b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3991fh f23043c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4000fq(BinderC3991fh fhVar, zzkj zzkjVar, zzm zzmVar) {
        this.f23043c = fhVar;
        this.f23041a = zzkjVar;
        this.f23042b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        C4103jl jlVar3;
        jlVar = this.f23043c.f23012a;
        jlVar.m18554o();
        if (this.f23041a.m18239a() == null) {
            jlVar3 = this.f23043c.f23012a;
            jlVar3.m18570b(this.f23041a, this.f23042b);
            return;
        }
        jlVar2 = this.f23043c.f23012a;
        jlVar2.m18586a(this.f23041a, this.f23042b);
    }
}
