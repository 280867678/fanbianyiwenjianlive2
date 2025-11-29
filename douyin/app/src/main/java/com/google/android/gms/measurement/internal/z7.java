package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class z7 implements Runnable {
    private final /* synthetic */ n7 o0;
    private final /* synthetic */ r7 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z7(r7 r7Var, n7 n7Var) {
        this.p0 = r7Var;
        this.o0 = n7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        o3Var = this.p0.f6626d;
        if (o3Var == null) {
            this.p0.b().u().a("Failed to send current screen to service");
            return;
        }
        try {
            if (this.o0 == null) {
                o3Var.a(0L, (String) null, (String) null, this.p0.f().getPackageName());
            } else {
                o3Var.a(this.o0.f6586c, this.o0.f6584a, this.o0.f6585b, this.p0.f().getPackageName());
            }
            this.p0.J();
        } catch (RemoteException e) {
            this.p0.b().u().a("Failed to send current screen to the service", e);
        }
    }
}
