package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class h4 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ i4 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h4(i4 i4Var, boolean z) {
        this.p0 = i4Var;
        this.o0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9Var = this.p0.f6511a;
        l9Var.a(this.o0);
    }
}
