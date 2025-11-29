package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class u7 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ zzm p0;
    private final /* synthetic */ r7 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u7(r7 r7Var, AtomicReference atomicReference, zzm zzmVar) {
        this.q0 = r7Var;
        this.o0 = atomicReference;
        this.p0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        synchronized (this.o0) {
            try {
                o3Var = this.q0.f6626d;
            } catch (RemoteException e) {
                this.q0.b().u().a("Failed to get app instance id", e);
                this.o0.notify();
            }
            if (o3Var == null) {
                this.q0.b().u().a("Failed to get app instance id");
                this.o0.notify();
                return;
            }
            this.o0.set(o3Var.c(this.p0));
            String str = (String) this.o0.get();
            if (str != null) {
                this.q0.o().a(str);
                this.q0.k().l.a(str);
            }
            this.q0.J();
            this.o0.notify();
        }
    }
}
