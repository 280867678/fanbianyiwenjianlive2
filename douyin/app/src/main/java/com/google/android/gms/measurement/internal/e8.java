package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zb;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class e8 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ zzm q0;
    private final /* synthetic */ zb r0;
    private final /* synthetic */ r7 s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e8(r7 r7Var, String str, String str2, zzm zzmVar, zb zbVar) {
        this.s0 = r7Var;
        this.o0 = str;
        this.p0 = str2;
        this.q0 = zzmVar;
        this.r0 = zbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 o3Var;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            o3Var = this.s0.f6626d;
            if (o3Var == null) {
                this.s0.b().u().a("Failed to get conditional properties", this.o0, this.p0);
                return;
            }
            arrayList = s9.b(o3Var.a(this.o0, this.p0, this.q0));
            this.s0.J();
        } catch (RemoteException e) {
            this.s0.b().u().a("Failed to get conditional properties", this.o0, this.p0, e);
        } finally {
            this.s0.j().a(this.r0, arrayList);
        }
    }
}
