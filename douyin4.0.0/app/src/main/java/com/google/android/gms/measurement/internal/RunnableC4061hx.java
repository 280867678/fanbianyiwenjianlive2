package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hx */
/* loaded from: classes.dex */
public final class RunnableC4061hx implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ zzm f23206a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC3771lz f23207b;

    /* renamed from: c */
    private final /* synthetic */ C4055hr f23208c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4061hx(C4055hr hrVar, zzm zzmVar, AbstractC3771lz lzVar) {
        this.f23208c = hrVar;
        this.f23206a = zzmVar;
        this.f23207b = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        String str = null;
        try {
            doVar = this.f23208c.f23184b;
            if (doVar == null) {
                this.f23208c.mo18276C_().m19035I_().m19014a("Failed to get app instance id");
                return;
            }
            str = doVar.mo18806c(this.f23206a);
            if (str != null) {
                this.f23208c.mo18264b().m18768a(str);
                this.f23208c.mo18277B_().f22863j.m18978a(str);
            }
            this.f23208c.m18693J();
        } catch (RemoteException e) {
            this.f23208c.mo18276C_().m19035I_().m19013a("Failed to get app instance id", e);
        } finally {
            this.f23208c.mo18274E_().m18491a(this.f23207b, str);
        }
    }
}
