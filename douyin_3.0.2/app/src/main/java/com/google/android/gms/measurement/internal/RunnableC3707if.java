package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.if */
/* loaded from: classes.dex */
public final class RunnableC3707if implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21215a;

    /* renamed from: b */
    private final /* synthetic */ String f21216b;

    /* renamed from: c */
    private final /* synthetic */ String f21217c;

    /* renamed from: d */
    private final /* synthetic */ String f21218d;

    /* renamed from: e */
    private final /* synthetic */ zzm f21219e;

    /* renamed from: f */
    private final /* synthetic */ C3692hr f21220f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3707if(C3692hr hrVar, AtomicReference atomicReference, String str, String str2, String str3, zzm zzmVar) {
        this.f21220f = hrVar;
        this.f21215a = atomicReference;
        this.f21216b = str;
        this.f21217c = str2;
        this.f21218d = str3;
        this.f21219e = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        synchronized (this.f21215a) {
            try {
                doVar = this.f21220f.f21158b;
            } catch (RemoteException e) {
                this.f21220f.mo15690D_().m16450J_().m16426a("Failed to get conditional properties", C3589dw.m16443a(this.f21216b), this.f21217c, e);
                this.f21215a.set(Collections.emptyList());
                this.f21215a.notify();
            }
            if (doVar == null) {
                this.f21220f.mo15690D_().m16450J_().m16426a("Failed to get conditional properties", C3589dw.m16443a(this.f21216b), this.f21217c, this.f21218d);
                this.f21215a.set(Collections.emptyList());
                this.f21215a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f21216b)) {
                this.f21215a.set(doVar.mo16229a(this.f21217c, this.f21218d, this.f21219e));
            } else {
                this.f21215a.set(doVar.mo16228a(this.f21216b, this.f21217c, this.f21218d));
            }
            this.f21220f.m16108J();
            this.f21215a.notify();
        }
    }
}
