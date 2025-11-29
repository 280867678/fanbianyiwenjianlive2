package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hy */
/* loaded from: classes.dex */
public final class RunnableC3699hy implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f21183a;

    /* renamed from: b */
    private final /* synthetic */ String f21184b;

    /* renamed from: c */
    private final /* synthetic */ AbstractC3408lz f21185c;

    /* renamed from: d */
    private final /* synthetic */ C3692hr f21186d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3699hy(C3692hr hrVar, zzan zzanVar, String str, AbstractC3408lz lzVar) {
        this.f21186d = hrVar;
        this.f21183a = zzanVar;
        this.f21184b = str;
        this.f21185c = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        byte[] bArr = null;
        try {
            doVar = this.f21186d.f21158b;
            if (doVar == null) {
                this.f21186d.mo15690D_().m16450J_().m16429a("Discarding data. Failed to send event to service to bundle");
                return;
            }
            bArr = doVar.mo16237a(this.f21183a, this.f21184b);
            this.f21186d.m16108J();
        } catch (RemoteException e) {
            this.f21186d.mo15690D_().m16450J_().m16428a("Failed to send event to the service to bundle", e);
        } finally {
            this.f21186d.mo15688F_().m15903a(this.f21185c, bArr);
        }
    }
}
