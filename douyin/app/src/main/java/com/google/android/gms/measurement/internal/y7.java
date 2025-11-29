package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zb;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class y7 implements Runnable {
    private final /* synthetic */ zzan o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ zb q0;
    private final /* synthetic */ r7 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y7(r7 r7Var, zzan zzanVar, String str, zb zbVar) {
        this.r0 = r7Var;
        this.o0 = zzanVar;
        this.p0 = str;
        this.q0 = zbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        byte[] bArr = null;
        try {
            o3Var = this.r0.f6626d;
            if (o3Var == null) {
                this.r0.b().u().a("Discarding data. Failed to send event to service to bundle");
                return;
            }
            bArr = o3Var.a(this.o0, this.p0);
            this.r0.J();
        } catch (RemoteException e) {
            this.r0.b().u().a("Failed to send event to the service to bundle", e);
        } finally {
            this.r0.j().a(this.q0, bArr);
        }
    }
}
