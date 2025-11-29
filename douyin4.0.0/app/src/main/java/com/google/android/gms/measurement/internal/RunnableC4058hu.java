package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hu */
/* loaded from: classes.dex */
public final class RunnableC4058hu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23198a;

    /* renamed from: b */
    private final /* synthetic */ zzm f23199b;

    /* renamed from: c */
    private final /* synthetic */ C4055hr f23200c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4058hu(C4055hr hrVar, AtomicReference atomicReference, zzm zzmVar) {
        this.f23200c = hrVar;
        this.f23198a = atomicReference;
        this.f23199b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        synchronized (this.f23198a) {
            try {
                doVar = this.f23200c.f23184b;
            } catch (RemoteException e) {
                this.f23200c.mo18276C_().m19035I_().m19013a("Failed to get app instance id", e);
                this.f23198a.notify();
            }
            if (doVar == null) {
                this.f23200c.mo18276C_().m19035I_().m19014a("Failed to get app instance id");
                this.f23198a.notify();
                return;
            }
            this.f23198a.set(doVar.mo18806c(this.f23199b));
            String str = (String) this.f23198a.get();
            if (str != null) {
                this.f23200c.mo18264b().m18768a(str);
                this.f23200c.mo18277B_().f22863j.m18978a(str);
            }
            this.f23200c.m18693J();
            this.f23198a.notify();
        }
    }
}
