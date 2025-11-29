package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
final class v5 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ long r0;
    private final /* synthetic */ h5 s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v5(h5 h5Var, String str, String str2, String str3, long j) {
        this.s0 = h5Var;
        this.o0 = str;
        this.p0 = str2;
        this.q0 = str3;
        this.r0 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9 l9Var;
        l9 l9Var2;
        String str = this.o0;
        if (str == null) {
            l9Var2 = this.s0.f6501d;
            l9Var2.t().D().a(this.p0, (n7) null);
            return;
        }
        n7 n7Var = new n7(this.q0, str, this.r0);
        l9Var = this.s0.f6501d;
        l9Var.t().D().a(this.p0, n7Var);
    }
}
