package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hz */
/* loaded from: classes.dex */
public final class RunnableC4063hz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4051hn f23213a;

    /* renamed from: b */
    private final /* synthetic */ C4055hr f23214b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4063hz(C4055hr hrVar, C4051hn hnVar) {
        this.f23214b = hrVar;
        this.f23213a = hnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23214b.f23184b;
        if (doVar == null) {
            this.f23214b.mo18276C_().m19035I_().m19014a("Failed to send current screen to service");
            return;
        }
        try {
            if (this.f23213a == null) {
                doVar.mo18825a(0L, (String) null, (String) null, this.f23214b.mo18272G_().getPackageName());
            } else {
                doVar.mo18825a(this.f23213a.f23174c, this.f23213a.f23172a, this.f23213a.f23173b, this.f23214b.mo18272G_().getPackageName());
            }
            this.f23214b.m18693J();
        } catch (RemoteException e) {
            this.f23214b.mo18276C_().m19035I_().m19013a("Failed to send current screen to the service", e);
        }
    }
}
