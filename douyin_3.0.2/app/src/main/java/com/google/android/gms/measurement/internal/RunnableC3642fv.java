package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fv */
/* loaded from: classes.dex */
final class RunnableC3642fv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f21028a;

    /* renamed from: b */
    private final /* synthetic */ String f21029b;

    /* renamed from: c */
    private final /* synthetic */ String f21030c;

    /* renamed from: d */
    private final /* synthetic */ long f21031d;

    /* renamed from: e */
    private final /* synthetic */ BinderC3628fh f21032e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3642fv(BinderC3628fh fhVar, String str, String str2, String str3, long j) {
        this.f21032e = fhVar;
        this.f21028a = str;
        this.f21029b = str2;
        this.f21030c = str3;
        this.f21031d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        C3740jl jlVar2;
        String str = this.f21028a;
        if (str == null) {
            jlVar2 = this.f21032e.f20986a;
            jlVar2.m15967s().m16312v().m16121a(this.f21029b, (C3688hn) null);
            return;
        }
        C3688hn hnVar = new C3688hn(this.f21030c, str, this.f21031d);
        jlVar = this.f21032e.f20986a;
        jlVar.m15967s().m16312v().m16121a(this.f21029b, hnVar);
    }
}
