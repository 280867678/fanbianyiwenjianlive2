package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fv */
/* loaded from: classes.dex */
final class RunnableC4005fv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f23054a;

    /* renamed from: b */
    private final /* synthetic */ String f23055b;

    /* renamed from: c */
    private final /* synthetic */ String f23056c;

    /* renamed from: d */
    private final /* synthetic */ long f23057d;

    /* renamed from: e */
    private final /* synthetic */ BinderC3991fh f23058e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4005fv(BinderC3991fh fhVar, String str, String str2, String str3, long j) {
        this.f23058e = fhVar;
        this.f23054a = str;
        this.f23055b = str2;
        this.f23056c = str3;
        this.f23057d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        C4103jl jlVar2;
        String str = this.f23054a;
        if (str == null) {
            jlVar2 = this.f23058e.f23012a;
            jlVar2.m18552s().m18897v().m18706a(this.f23055b, (C4051hn) null);
            return;
        }
        C4051hn hnVar = new C4051hn(this.f23056c, str, this.f23057d);
        jlVar = this.f23058e.f23012a;
        jlVar.m18552s().m18897v().m18706a(this.f23055b, hnVar);
    }
}
