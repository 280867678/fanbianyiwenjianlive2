package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ia */
/* loaded from: classes.dex */
public final class RunnableC3702ia implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21195a;

    /* renamed from: b */
    private final /* synthetic */ C3692hr f21196b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3702ia(C3692hr hrVar, zzm zzmVar) {
        this.f21196b = hrVar;
        this.f21195a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21196b.f21158b;
        if (doVar == null) {
            this.f21196b.mo15690D_().m16450J_().m16429a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            doVar.mo16223b(this.f21195a);
            this.f21196b.m16108J();
        } catch (RemoteException e) {
            this.f21196b.mo15690D_().m16450J_().m16428a("Failed to send measurementEnabled to the service", e);
        }
    }
}
