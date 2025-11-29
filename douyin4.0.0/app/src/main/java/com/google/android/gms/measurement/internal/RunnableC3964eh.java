package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eh */
/* loaded from: classes.dex */
final class RunnableC3964eh implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f22846a;

    /* renamed from: b */
    private final /* synthetic */ C3965ei f22847b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3964eh(C3965ei eiVar, boolean z) {
        this.f22847b = eiVar;
        this.f22846a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4103jl jlVar;
        jlVar = this.f22847b.f22849b;
        jlVar.m18576a(this.f22846a);
    }
}
