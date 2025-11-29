package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class c8 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ boolean p0;
    private final /* synthetic */ zzv q0;
    private final /* synthetic */ zzm r0;
    private final /* synthetic */ zzv s0;
    private final /* synthetic */ r7 t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c8(r7 r7Var, boolean z, boolean z2, zzv zzvVar, zzm zzmVar, zzv zzvVar2) {
        this.t0 = r7Var;
        this.o0 = z;
        this.p0 = z2;
        this.q0 = zzvVar;
        this.r0 = zzmVar;
        this.s0 = zzvVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        o3Var = this.t0.f6626d;
        if (o3Var == null) {
            this.t0.b().u().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.o0) {
            this.t0.a(o3Var, this.p0 ? null : this.q0, this.r0);
        } else {
            try {
                if (TextUtils.isEmpty(this.s0.o0)) {
                    o3Var.a(this.q0, this.r0);
                } else {
                    o3Var.a(this.q0);
                }
            } catch (RemoteException e) {
                this.t0.b().u().a("Failed to send conditional user property to the service", e);
            }
        }
        this.t0.J();
    }
}
