package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ig */
/* loaded from: classes.dex */
public final class RunnableC3708ig implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f21221a;

    /* renamed from: b */
    private final /* synthetic */ String f21222b;

    /* renamed from: c */
    private final /* synthetic */ boolean f21223c;

    /* renamed from: d */
    private final /* synthetic */ zzm f21224d;

    /* renamed from: e */
    private final /* synthetic */ AbstractC3408lz f21225e;

    /* renamed from: f */
    private final /* synthetic */ C3692hr f21226f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3708ig(C3692hr hrVar, String str, String str2, boolean z, zzm zzmVar, AbstractC3408lz lzVar) {
        this.f21226f = hrVar;
        this.f21221a = str;
        this.f21222b = str2;
        this.f21223c = z;
        this.f21224d = zzmVar;
        this.f21225e = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        Bundle bundle = new Bundle();
        try {
            doVar = this.f21226f.f21158b;
            if (doVar == null) {
                this.f21226f.mo15690D_().m16450J_().m16427a("Failed to get user properties", this.f21221a, this.f21222b);
                return;
            }
            bundle = C3748js.m15888a(doVar.mo16226a(this.f21221a, this.f21222b, this.f21223c, this.f21224d));
            this.f21226f.m16108J();
        } catch (RemoteException e) {
            this.f21226f.mo15690D_().m16450J_().m16427a("Failed to get user properties", this.f21221a, e);
        } finally {
            this.f21226f.mo15688F_().m15907a(this.f21225e, bundle);
        }
    }
}
