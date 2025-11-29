package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hs */
/* loaded from: classes.dex */
public final class RunnableC4056hs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23190a;

    /* renamed from: b */
    private final /* synthetic */ zzm f23191b;

    /* renamed from: c */
    private final /* synthetic */ boolean f23192c;

    /* renamed from: d */
    private final /* synthetic */ C4055hr f23193d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4056hs(C4055hr hrVar, AtomicReference atomicReference, zzm zzmVar, boolean z) {
        this.f23193d = hrVar;
        this.f23190a = atomicReference;
        this.f23191b = zzmVar;
        this.f23192c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        synchronized (this.f23190a) {
            try {
                doVar = this.f23193d.f23184b;
            } catch (RemoteException e) {
                this.f23193d.mo18276C_().m19035I_().m19013a("Failed to get user properties", e);
                this.f23190a.notify();
            }
            if (doVar == null) {
                this.f23193d.mo18276C_().m19035I_().m19014a("Failed to get user properties");
                this.f23190a.notify();
                return;
            }
            this.f23190a.set(doVar.mo18818a(this.f23191b, this.f23192c));
            this.f23193d.m18693J();
            this.f23190a.notify();
        }
    }
}
