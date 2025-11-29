package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class q5 implements Runnable {
    private final /* synthetic */ zzkj o0;
    private final /* synthetic */ zzm p0;
    private final /* synthetic */ h5 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q5(h5 h5Var, zzkj zzkjVar, zzm zzmVar) {
        this.q0 = h5Var;
        this.o0 = zzkjVar;
        this.p0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        l9 l9Var3;
        l9Var = this.q0.f6501d;
        l9Var.r();
        if (this.o0.zza() == null) {
            l9Var3 = this.q0.f6501d;
            l9Var3.b(this.o0, this.p0);
            return;
        }
        l9Var2 = this.q0.f6501d;
        l9Var2.a(this.o0, this.p0);
    }
}
