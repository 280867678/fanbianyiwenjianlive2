package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zb;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class g8 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ boolean q0;
    private final /* synthetic */ zzm r0;
    private final /* synthetic */ zb s0;
    private final /* synthetic */ r7 t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g8(r7 r7Var, String str, String str2, boolean z, zzm zzmVar, zb zbVar) {
        this.t0 = r7Var;
        this.o0 = str;
        this.p0 = str2;
        this.q0 = z;
        this.r0 = zzmVar;
        this.s0 = zbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        Bundle bundle = new Bundle();
        try {
            o3Var = this.t0.f6626d;
            if (o3Var == null) {
                this.t0.b().u().a("Failed to get user properties", this.o0, this.p0);
                return;
            }
            bundle = s9.a(o3Var.a(this.o0, this.p0, this.q0, this.r0));
            this.t0.J();
        } catch (RemoteException e) {
            this.t0.b().u().a("Failed to get user properties", this.o0, e);
        } finally {
            this.t0.j().a(this.s0, bundle);
        }
    }
}
