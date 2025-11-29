package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zb;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class x7 implements Runnable {
    private final /* synthetic */ zzm o0;
    private final /* synthetic */ zb p0;
    private final /* synthetic */ r7 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x7(r7 r7Var, zzm zzmVar, zb zbVar) {
        this.q0 = r7Var;
        this.o0 = zzmVar;
        this.p0 = zbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        String str = null;
        try {
            o3Var = this.q0.f6626d;
            if (o3Var == null) {
                this.q0.b().u().a("Failed to get app instance id");
                return;
            }
            str = o3Var.c(this.o0);
            if (str != null) {
                this.q0.o().a(str);
                this.q0.k().l.a(str);
            }
            this.q0.J();
        } catch (RemoteException e) {
            this.q0.b().u().a("Failed to get app instance id", e);
        } finally {
            this.q0.j().a(this.p0, str);
        }
    }
}
