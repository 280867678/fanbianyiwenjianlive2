package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class s7 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ zzm p0;
    private final /* synthetic */ boolean q0;
    private final /* synthetic */ r7 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s7(r7 r7Var, AtomicReference atomicReference, zzm zzmVar, boolean z) {
        this.r0 = r7Var;
        this.o0 = atomicReference;
        this.p0 = zzmVar;
        this.q0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        synchronized (this.o0) {
            try {
                o3Var = this.r0.f6626d;
            } catch (RemoteException e) {
                this.r0.b().u().a("Failed to get user properties", e);
                this.o0.notify();
            }
            if (o3Var == null) {
                this.r0.b().u().a("Failed to get user properties");
                this.o0.notify();
                return;
            }
            this.o0.set(o3Var.a(this.p0, this.q0));
            this.r0.J();
            this.o0.notify();
        }
    }
}
