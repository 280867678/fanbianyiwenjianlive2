package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hy */
/* loaded from: classes.dex */
public final class RunnableC4062hy implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzan f23209a;

    /* renamed from: b */
    private final /* synthetic */ String f23210b;

    /* renamed from: c */
    private final /* synthetic */ AbstractC3771lz f23211c;

    /* renamed from: d */
    private final /* synthetic */ C4055hr f23212d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4062hy(C4055hr hrVar, zzan zzanVar, String str, AbstractC3771lz lzVar) {
        this.f23212d = hrVar;
        this.f23209a = zzanVar;
        this.f23210b = str;
        this.f23211c = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        byte[] bArr = null;
        try {
            doVar = this.f23212d.f23184b;
            if (doVar == null) {
                this.f23212d.mo18276C_().m19035I_().m19014a("Discarding data. Failed to send event to service to bundle");
                return;
            }
            bArr = doVar.mo18822a(this.f23209a, this.f23210b);
            this.f23212d.m18693J();
        } catch (RemoteException e) {
            this.f23212d.mo18276C_().m19035I_().m19013a("Failed to send event to the service to bundle", e);
        } finally {
            this.f23212d.mo18274E_().m18488a(this.f23211c, bArr);
        }
    }
}
