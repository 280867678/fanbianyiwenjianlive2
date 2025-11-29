package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hv */
/* loaded from: classes.dex */
public final class RunnableC4059hv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23201a;

    /* renamed from: b */
    private final /* synthetic */ C4055hr f23202b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4059hv(C4055hr hrVar, zzm zzmVar) {
        this.f23202b = hrVar;
        this.f23201a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23202b.f23184b;
        if (doVar == null) {
            this.f23202b.mo18276C_().m19035I_().m19014a("Failed to reset data on the service; null service");
            return;
        }
        try {
            doVar.mo18805d(this.f23201a);
        } catch (RemoteException e) {
            this.f23202b.mo18276C_().m19035I_().m19013a("Failed to reset data on the service", e);
        }
        this.f23202b.m18693J();
    }
}
