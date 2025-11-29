package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class o7 implements Runnable {
    private final /* synthetic */ n7 o0;
    private final /* synthetic */ m7 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o7(m7 m7Var, n7 n7Var) {
        this.p0 = m7Var;
        this.o0 = n7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.a(this.o0, false);
        m7 m7Var = this.p0;
        m7Var.f6570c = null;
        m7Var.r().a((n7) null);
    }
}
