package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hv */
/* loaded from: classes.dex */
public final class RunnableC3696hv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21175a;

    /* renamed from: b */
    private final /* synthetic */ C3692hr f21176b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3696hv(C3692hr hrVar, zzm zzmVar) {
        this.f21176b = hrVar;
        this.f21175a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21176b.f21158b;
        if (doVar == null) {
            this.f21176b.mo15690D_().m16450J_().m16429a("Failed to reset data on the service; null service");
            return;
        }
        try {
            doVar.mo16220d(this.f21175a);
        } catch (RemoteException e) {
            this.f21176b.mo15690D_().m16450J_().m16428a("Failed to reset data on the service", e);
        }
        this.f21176b.m16108J();
    }
}
