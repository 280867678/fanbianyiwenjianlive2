package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class m5 implements Runnable {
    private final /* synthetic */ zzm o0;
    private final /* synthetic */ h5 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m5(h5 h5Var, zzm zzmVar) {
        this.p0 = h5Var;
        this.o0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.p0.f6501d;
        l9Var.r();
        l9Var2 = this.p0.f6501d;
        l9Var2.a(this.o0);
    }
}
