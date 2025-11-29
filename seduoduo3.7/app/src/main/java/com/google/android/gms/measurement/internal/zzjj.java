package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21823a;

    /* renamed from: b */
    public final /* synthetic */ zziv f21824b;

    public zzjj(zziv zzivVar, zzn zznVar) {
        this.f21824b = zzivVar;
        this.f21823a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21824b.f21771d;
        if (zzepVar == null) {
            this.f21824b.mo22086h().m22576s().m22567a("Failed to send consent settings to service");
            return;
        }
        try {
            zzepVar.mo22346c(this.f21823a);
            this.f21824b.m22230J();
        } catch (RemoteException e) {
            this.f21824b.mo22086h().m22576s().m22566a("Failed to send consent settings to the service", e);
        }
    }
}
