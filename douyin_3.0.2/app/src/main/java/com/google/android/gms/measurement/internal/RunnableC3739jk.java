package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jk */
/* loaded from: classes.dex */
public final class RunnableC3739jk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3746jq f21295a;

    /* renamed from: b */
    private final /* synthetic */ C3740jl f21296b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3739jk(C3740jl jlVar, C3746jq jqVar) {
        this.f21296b = jlVar;
        this.f21295a = jqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21296b.m16004a(this.f21295a);
        this.f21296b.m16017a();
    }
}
