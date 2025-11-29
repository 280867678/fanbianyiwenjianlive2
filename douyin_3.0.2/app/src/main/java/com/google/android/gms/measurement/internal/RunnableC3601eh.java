package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eh */
/* loaded from: classes.dex */
final class RunnableC3601eh implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f20820a;

    /* renamed from: b */
    private final /* synthetic */ C3602ei f20821b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3601eh(C3602ei eiVar, boolean z) {
        this.f20821b = eiVar;
        this.f20820a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3740jl jlVar;
        jlVar = this.f20821b.f20823b;
        jlVar.m15991a(this.f20820a);
    }
}
