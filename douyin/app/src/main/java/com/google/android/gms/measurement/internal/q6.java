package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class q6 implements Runnable {
    private final /* synthetic */ c6 o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q6(i6 i6Var, c6 c6Var) {
        this.p0 = i6Var;
        this.o0 = c6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0);
    }
}
