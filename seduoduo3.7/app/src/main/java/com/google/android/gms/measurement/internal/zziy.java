package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zziy implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21787a;

    /* renamed from: b */
    public final /* synthetic */ zziv f21788b;

    public zziy(zziv zzivVar, zzn zznVar) {
        this.f21788b = zzivVar;
        this.f21787a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21788b.f21771d;
        if (zzepVar == null) {
            this.f21788b.mo22086h().m22576s().m22567a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            zzepVar.mo22344e(this.f21787a);
        } catch (RemoteException e) {
            this.f21788b.mo22086h().m22576s().m22566a("Failed to reset data on the service: remote exception", e);
        }
        this.f21788b.m22230J();
    }
}
