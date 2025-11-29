package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.id */
/* loaded from: classes.dex */
public final class RunnableC4068id implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23230a;

    /* renamed from: b */
    private final /* synthetic */ boolean f23231b;

    /* renamed from: c */
    private final /* synthetic */ zzan f23232c;

    /* renamed from: d */
    private final /* synthetic */ zzm f23233d;

    /* renamed from: e */
    private final /* synthetic */ String f23234e;

    /* renamed from: f */
    private final /* synthetic */ C4055hr f23235f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4068id(C4055hr hrVar, boolean z, boolean z2, zzan zzanVar, zzm zzmVar, String str) {
        this.f23235f = hrVar;
        this.f23230a = z;
        this.f23231b = z2;
        this.f23232c = zzanVar;
        this.f23233d = zzmVar;
        this.f23234e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23235f.f23184b;
        if (doVar == null) {
            this.f23235f.mo18276C_().m19035I_().m19014a("Discarding data. Failed to send event to service");
            return;
        }
        if (this.f23230a) {
            this.f23235f.m18684a(doVar, this.f23231b ? null : this.f23232c, this.f23233d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f23234e)) {
                    doVar.mo18823a(this.f23232c, this.f23233d);
                } else {
                    doVar.mo18821a(this.f23232c, this.f23234e, this.f23235f.mo18276C_().m19015y());
                }
            } catch (RemoteException e) {
                this.f23235f.mo18276C_().m19035I_().m19013a("Failed to send event to the service", e);
            }
        }
        this.f23235f.m18693J();
    }
}
