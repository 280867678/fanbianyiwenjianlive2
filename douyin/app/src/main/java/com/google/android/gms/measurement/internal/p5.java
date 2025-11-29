package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class p5 implements Runnable {
    private final /* synthetic */ zzan o0;
    private final /* synthetic */ zzm p0;
    private final /* synthetic */ h5 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p5(h5 h5Var, zzan zzanVar, zzm zzmVar) {
        this.q0 = h5Var;
        this.o0 = zzanVar;
        this.p0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        zzan b2 = this.q0.b(this.o0, this.p0);
        l9Var = this.q0.f6501d;
        l9Var.r();
        l9Var2 = this.q0.f6501d;
        l9Var2.a(b2, this.p0);
    }
}
