package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class a8 implements Runnable {
    private final /* synthetic */ zzm o0;
    private final /* synthetic */ r7 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a8(r7 r7Var, zzm zzmVar) {
        this.p0 = r7Var;
        this.o0 = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        o3Var = this.p0.f6626d;
        if (o3Var == null) {
            this.p0.b().u().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            o3Var.b(this.o0);
            this.p0.J();
        } catch (RemoteException e) {
            this.p0.b().u().a("Failed to send measurementEnabled to the service", e);
        }
    }
}
