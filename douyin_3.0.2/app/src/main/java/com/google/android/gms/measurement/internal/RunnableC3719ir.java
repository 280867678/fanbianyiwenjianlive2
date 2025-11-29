package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ir */
/* loaded from: classes.dex */
final class RunnableC3719ir implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3740jl f21254a;

    /* renamed from: b */
    private final /* synthetic */ Runnable f21255b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3719ir(C3718iq iqVar, C3740jl jlVar, Runnable runnable) {
        this.f21254a = jlVar;
        this.f21255b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21254a.m15969o();
        this.f21254a.m15996a(this.f21255b);
        this.f21254a.m15970n();
    }
}
