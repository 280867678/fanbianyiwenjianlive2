package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjg implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21811a;

    /* renamed from: b */
    public final /* synthetic */ zziv f21812b;

    public zzjg(zziv zzivVar, zzn zznVar) {
        this.f21812b = zzivVar;
        this.f21811a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21812b.f21771d;
        if (zzepVar == null) {
            this.f21812b.mo22086h().m22576s().m22567a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            zzepVar.mo22348b(this.f21811a);
            this.f21812b.m22230J();
        } catch (RemoteException e) {
            this.f21812b.mo22086h().m22576s().m22566a("Failed to send measurementEnabled to the service", e);
        }
    }
}
