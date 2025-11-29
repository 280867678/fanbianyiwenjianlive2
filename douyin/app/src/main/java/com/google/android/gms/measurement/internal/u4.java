package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class u4 implements Runnable {
    private final /* synthetic */ b5 o0;
    private final /* synthetic */ w3 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u4(r4 r4Var, b5 b5Var, w3 w3Var) {
        this.o0 = b5Var;
        this.p0 = w3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.o0.s() == null) {
            this.p0.u().a("Install Referrer Reporter is null");
            return;
        }
        q4 s = this.o0.s();
        s.f6614a.h();
        s.a(s.f6614a.f().getPackageName());
    }
}
