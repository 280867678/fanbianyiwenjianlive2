package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hs */
/* loaded from: classes.dex */
public final class RunnableC3693hs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21164a;

    /* renamed from: b */
    private final /* synthetic */ zzm f21165b;

    /* renamed from: c */
    private final /* synthetic */ boolean f21166c;

    /* renamed from: d */
    private final /* synthetic */ C3692hr f21167d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3693hs(C3692hr hrVar, AtomicReference atomicReference, zzm zzmVar, boolean z) {
        this.f21167d = hrVar;
        this.f21164a = atomicReference;
        this.f21165b = zzmVar;
        this.f21166c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        synchronized (this.f21164a) {
            try {
                doVar = this.f21167d.f21158b;
            } catch (RemoteException e) {
                this.f21167d.mo15690D_().m16450J_().m16428a("Failed to get user properties", e);
                this.f21164a.notify();
            }
            if (doVar == null) {
                this.f21167d.mo15690D_().m16450J_().m16429a("Failed to get user properties");
                this.f21164a.notify();
                return;
            }
            this.f21164a.set(doVar.mo16233a(this.f21165b, this.f21166c));
            this.f21167d.m16108J();
            this.f21164a.notify();
        }
    }
}
