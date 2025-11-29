package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class o5 implements Runnable {
    private final /* synthetic */ zzan o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ h5 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o5(h5 h5Var, zzan zzanVar, String str) {
        this.q0 = h5Var;
        this.o0 = zzanVar;
        this.p0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        l9Var = this.q0.f6501d;
        l9Var.r();
        l9Var2 = this.q0.f6501d;
        l9Var2.a(this.o0, this.p0);
    }
}
