package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hz */
/* loaded from: classes.dex */
public final class RunnableC3700hz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3688hn f21187a;

    /* renamed from: b */
    private final /* synthetic */ C3692hr f21188b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3700hz(C3692hr hrVar, C3688hn hnVar) {
        this.f21188b = hrVar;
        this.f21187a = hnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21188b.f21158b;
        if (doVar == null) {
            this.f21188b.mo15690D_().m16450J_().m16429a("Failed to send current screen to service");
            return;
        }
        try {
            if (this.f21187a == null) {
                doVar.mo16240a(0L, (String) null, (String) null, this.f21188b.mo15686H_().getPackageName());
            } else {
                doVar.mo16240a(this.f21187a.f21148c, this.f21187a.f21146a, this.f21187a.f21147b, this.f21188b.mo15686H_().getPackageName());
            }
            this.f21188b.m16108J();
        } catch (RemoteException e) {
            this.f21188b.mo15690D_().m16450J_().m16428a("Failed to send current screen to the service", e);
        }
    }
}
