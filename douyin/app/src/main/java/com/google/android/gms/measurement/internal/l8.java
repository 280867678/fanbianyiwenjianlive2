package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class l8 implements Runnable {
    private final /* synthetic */ o3 o0;
    private final /* synthetic */ k8 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l8(k8 k8Var, o3 o3Var) {
        this.p0 = k8Var;
        this.o0 = o3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.p0) {
            this.p0.o0 = false;
            if (!this.p0.q0.B()) {
                this.p0.q0.b().B().a("Connected to remote service");
                this.p0.q0.a(this.o0);
            }
        }
    }
}
