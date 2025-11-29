package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ia */
/* loaded from: classes.dex */
public final class RunnableC4065ia implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23221a;

    /* renamed from: b */
    private final /* synthetic */ C4055hr f23222b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4065ia(C4055hr hrVar, zzm zzmVar) {
        this.f23222b = hrVar;
        this.f23221a = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23222b.f23184b;
        if (doVar == null) {
            this.f23222b.mo18276C_().m19035I_().m19014a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            doVar.mo18808b(this.f23221a);
            this.f23222b.m18693J();
        } catch (RemoteException e) {
            this.f23222b.mo18276C_().m19035I_().m19013a("Failed to send measurementEnabled to the service", e);
        }
    }
}
