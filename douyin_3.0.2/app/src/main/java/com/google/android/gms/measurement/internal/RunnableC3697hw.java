package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hw */
/* loaded from: classes.dex */
public final class RunnableC3697hw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21177a;

    /* renamed from: b */
    private final /* synthetic */ boolean f21178b;

    /* renamed from: c */
    private final /* synthetic */ C3692hr f21179c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3697hw(C3692hr hrVar, zzm zzmVar, boolean z) {
        this.f21179c = hrVar;
        this.f21177a = zzmVar;
        this.f21178b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21179c.f21158b;
        if (doVar == null) {
            this.f21179c.mo15690D_().m16450J_().m16429a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            doVar.mo16234a(this.f21177a);
            if (this.f21178b) {
                this.f21179c.mo15669f().m16478D();
            }
            this.f21179c.m16099a(doVar, (AbstractSafeParcelable) null, this.f21177a);
            this.f21179c.m16108J();
        } catch (RemoteException e) {
            this.f21179c.mo15690D_().m16450J_().m16428a("Failed to send app launch to the service", e);
        }
    }
}
