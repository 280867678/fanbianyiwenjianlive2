package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class r8 implements Runnable {
    private final /* synthetic */ l9 o0;
    private final /* synthetic */ Runnable p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r8(q8 q8Var, l9 l9Var, Runnable runnable) {
        this.o0 = l9Var;
        this.p0 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o0.r();
        this.o0.a(this.p0);
        this.o0.p();
    }
}
