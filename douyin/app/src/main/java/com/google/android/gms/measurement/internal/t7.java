package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class t7 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ zzkj p0;
    private final /* synthetic */ zzm q0;
    private final /* synthetic */ r7 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t7(r7 r7Var, boolean z, zzkj zzkjVar, zzm zzmVar) {
        this.r0 = r7Var;
        this.o0 = z;
        this.p0 = zzkjVar;
        this.q0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        o3Var = this.r0.f6626d;
        if (o3Var == null) {
            this.r0.b().u().a("Discarding data. Failed to set user attribute");
            return;
        }
        this.r0.a(o3Var, this.o0 ? null : this.p0, this.q0);
        this.r0.J();
    }
}
