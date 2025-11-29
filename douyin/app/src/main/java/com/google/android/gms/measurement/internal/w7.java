package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class w7 implements Runnable {
    private final /* synthetic */ zzm o0;
    private final /* synthetic */ boolean p0;
    private final /* synthetic */ r7 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w7(r7 r7Var, zzm zzmVar, boolean z) {
        this.q0 = r7Var;
        this.o0 = zzmVar;
        this.p0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        o3Var = this.q0.f6626d;
        if (o3Var == null) {
            this.q0.b().u().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            o3Var.d(this.o0);
            if (this.p0) {
                this.q0.t().D();
            }
            this.q0.a(o3Var, (AbstractSafeParcelable) null, this.o0);
            this.q0.J();
        } catch (RemoteException e) {
            this.q0.b().u().a("Failed to send app launch to the service", e);
        }
    }
}
