package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ir */
/* loaded from: classes.dex */
final class RunnableC4082ir implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4103jl f23280a;

    /* renamed from: b */
    private final /* synthetic */ Runnable f23281b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4082ir(C4081iq iqVar, C4103jl jlVar, Runnable runnable) {
        this.f23280a = jlVar;
        this.f23281b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23280a.m18554o();
        this.f23280a.m18581a(this.f23281b);
        this.f23280a.m18555n();
    }
}
