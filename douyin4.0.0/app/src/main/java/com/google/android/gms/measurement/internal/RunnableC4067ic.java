package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ic */
/* loaded from: classes.dex */
public final class RunnableC4067ic implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23224a;

    /* renamed from: b */
    private final /* synthetic */ boolean f23225b;

    /* renamed from: c */
    private final /* synthetic */ zzv f23226c;

    /* renamed from: d */
    private final /* synthetic */ zzm f23227d;

    /* renamed from: e */
    private final /* synthetic */ zzv f23228e;

    /* renamed from: f */
    private final /* synthetic */ C4055hr f23229f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4067ic(C4055hr hrVar, boolean z, boolean z2, zzv zzvVar, zzm zzmVar, zzv zzvVar2) {
        this.f23229f = hrVar;
        this.f23224a = z;
        this.f23225b = z2;
        this.f23226c = zzvVar;
        this.f23227d = zzmVar;
        this.f23228e = zzvVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23229f.f23184b;
        if (doVar == null) {
            this.f23229f.mo18276C_().m19035I_().m19014a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.f23224a) {
            this.f23229f.m18684a(doVar, this.f23225b ? null : this.f23226c, this.f23227d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f23228e.f23568a)) {
                    doVar.mo18816a(this.f23226c, this.f23227d);
                } else {
                    doVar.mo18817a(this.f23226c);
                }
            } catch (RemoteException e) {
                this.f23229f.mo18276C_().m19035I_().m19013a("Failed to send conditional user property to the service", e);
            }
        }
        this.f23229f.m18693J();
    }
}
