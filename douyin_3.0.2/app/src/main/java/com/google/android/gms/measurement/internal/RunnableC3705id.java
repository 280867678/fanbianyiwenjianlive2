package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.id */
/* loaded from: classes.dex */
public final class RunnableC3705id implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21204a;

    /* renamed from: b */
    private final /* synthetic */ boolean f21205b;

    /* renamed from: c */
    private final /* synthetic */ zzan f21206c;

    /* renamed from: d */
    private final /* synthetic */ zzm f21207d;

    /* renamed from: e */
    private final /* synthetic */ String f21208e;

    /* renamed from: f */
    private final /* synthetic */ C3692hr f21209f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3705id(C3692hr hrVar, boolean z, boolean z2, zzan zzanVar, zzm zzmVar, String str) {
        this.f21209f = hrVar;
        this.f21204a = z;
        this.f21205b = z2;
        this.f21206c = zzanVar;
        this.f21207d = zzmVar;
        this.f21208e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21209f.f21158b;
        if (doVar == null) {
            this.f21209f.mo15690D_().m16450J_().m16429a("Discarding data. Failed to send event to service");
            return;
        }
        if (this.f21204a) {
            this.f21209f.m16099a(doVar, this.f21205b ? null : this.f21206c, this.f21207d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f21208e)) {
                    doVar.mo16238a(this.f21206c, this.f21207d);
                } else {
                    doVar.mo16236a(this.f21206c, this.f21208e, this.f21209f.mo15690D_().m16430y());
                }
            } catch (RemoteException e) {
                this.f21209f.mo15690D_().m16450J_().m16428a("Failed to send event to the service", e);
            }
        }
        this.f21209f.m16108J();
    }
}
