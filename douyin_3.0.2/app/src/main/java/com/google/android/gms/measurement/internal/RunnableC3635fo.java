package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fo */
/* loaded from: classes.dex */
final class RunnableC3635fo implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f21009a;

    /* renamed from: b */
    private final /* synthetic */ String f21010b;

    /* renamed from: c */
    private final /* synthetic */ BinderC3628fh f21011c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3635fo(BinderC3628fh fhVar, zzan zzanVar, String str) {
        this.f21011c = fhVar;
        this.f21009a = zzanVar;
        this.f21010b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        jlVar = this.f21011c.f20986a;
        jlVar.m15969o();
        jlVar2 = this.f21011c.f20986a;
        jlVar2.m16002a(this.f21009a, this.f21010b);
    }
}
