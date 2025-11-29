package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hw */
/* loaded from: classes.dex */
public final class RunnableC4060hw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23203a;

    /* renamed from: b */
    private final /* synthetic */ boolean f23204b;

    /* renamed from: c */
    private final /* synthetic */ C4055hr f23205c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4060hw(C4055hr hrVar, zzm zzmVar, boolean z) {
        this.f23205c = hrVar;
        this.f23203a = zzmVar;
        this.f23204b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23205c.f23184b;
        if (doVar == null) {
            this.f23205c.mo18276C_().m19035I_().m19014a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            doVar.mo18819a(this.f23203a);
            if (this.f23204b) {
                this.f23205c.mo18255f().m19063D();
            }
            this.f23205c.m18684a(doVar, (AbstractSafeParcelable) null, this.f23203a);
            this.f23205c.m18693J();
        } catch (RemoteException e) {
            this.f23205c.mo18276C_().m19035I_().m19013a("Failed to send app launch to the service", e);
        }
    }
}
