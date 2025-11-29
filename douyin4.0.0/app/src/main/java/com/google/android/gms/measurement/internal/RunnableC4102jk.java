package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jk */
/* loaded from: classes.dex */
public final class RunnableC4102jk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4109jq f23321a;

    /* renamed from: b */
    private final /* synthetic */ C4103jl f23322b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4102jk(C4103jl jlVar, C4109jq jqVar) {
        this.f23322b = jlVar;
        this.f23321a = jqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23322b.m18589a(this.f23321a);
        this.f23322b.m18602a();
    }
}
