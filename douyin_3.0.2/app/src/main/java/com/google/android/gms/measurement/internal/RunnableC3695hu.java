package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hu */
/* loaded from: classes.dex */
public final class RunnableC3695hu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21172a;

    /* renamed from: b */
    private final /* synthetic */ zzm f21173b;

    /* renamed from: c */
    private final /* synthetic */ C3692hr f21174c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3695hu(C3692hr hrVar, AtomicReference atomicReference, zzm zzmVar) {
        this.f21174c = hrVar;
        this.f21172a = atomicReference;
        this.f21173b = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        synchronized (this.f21172a) {
            try {
                doVar = this.f21174c.f21158b;
            } catch (RemoteException e) {
                this.f21174c.mo15690D_().m16450J_().m16428a("Failed to get app instance id", e);
                this.f21172a.notify();
            }
            if (doVar == null) {
                this.f21174c.mo15690D_().m16450J_().m16429a("Failed to get app instance id");
                this.f21172a.notify();
                return;
            }
            this.f21172a.set(doVar.mo16221c(this.f21173b));
            String str = (String) this.f21172a.get();
            if (str != null) {
                this.f21174c.mo15678b().m16183a(str);
                this.f21174c.mo15691C_().f20837j.m16393a(str);
            }
            this.f21174c.m16108J();
            this.f21172a.notify();
        }
    }
}
