package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ic */
/* loaded from: classes.dex */
public final class RunnableC3704ic implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21198a;

    /* renamed from: b */
    private final /* synthetic */ boolean f21199b;

    /* renamed from: c */
    private final /* synthetic */ zzv f21200c;

    /* renamed from: d */
    private final /* synthetic */ zzm f21201d;

    /* renamed from: e */
    private final /* synthetic */ zzv f21202e;

    /* renamed from: f */
    private final /* synthetic */ C3692hr f21203f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3704ic(C3692hr hrVar, boolean z, boolean z2, zzv zzvVar, zzm zzmVar, zzv zzvVar2) {
        this.f21203f = hrVar;
        this.f21198a = z;
        this.f21199b = z2;
        this.f21200c = zzvVar;
        this.f21201d = zzmVar;
        this.f21202e = zzvVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21203f.f21158b;
        if (doVar == null) {
            this.f21203f.mo15690D_().m16450J_().m16429a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.f21198a) {
            this.f21203f.m16099a(doVar, this.f21199b ? null : this.f21200c, this.f21201d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f21202e.f21542a)) {
                    doVar.mo16231a(this.f21200c, this.f21201d);
                } else {
                    doVar.mo16232a(this.f21200c);
                }
            } catch (RemoteException e) {
                this.f21203f.mo15690D_().m16450J_().m16428a("Failed to send conditional user property to the service", e);
            }
        }
        this.f21203f.m16108J();
    }
}
