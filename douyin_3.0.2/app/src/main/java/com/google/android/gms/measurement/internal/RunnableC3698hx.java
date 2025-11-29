package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hx */
/* loaded from: classes.dex */
public final class RunnableC3698hx implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f21180a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC3408lz f21181b;

    /* renamed from: c */
    private final /* synthetic */ C3692hr f21182c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3698hx(C3692hr hrVar, zzm zzmVar, AbstractC3408lz lzVar) {
        this.f21182c = hrVar;
        this.f21180a = zzmVar;
        this.f21181b = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        String str = null;
        try {
            doVar = this.f21182c.f21158b;
            if (doVar == null) {
                this.f21182c.mo15690D_().m16450J_().m16429a("Failed to get app instance id");
                return;
            }
            str = doVar.mo16221c(this.f21180a);
            if (str != null) {
                this.f21182c.mo15678b().m16183a(str);
                this.f21182c.mo15691C_().f20837j.m16393a(str);
            }
            this.f21182c.m16108J();
        } catch (RemoteException e) {
            this.f21182c.mo15690D_().m16450J_().m16428a("Failed to get app instance id", e);
        } finally {
            this.f21182c.mo15688F_().m15906a(this.f21181b, str);
        }
    }
}
