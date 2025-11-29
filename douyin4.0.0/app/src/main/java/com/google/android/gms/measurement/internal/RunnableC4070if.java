package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.if */
/* loaded from: classes.dex */
public final class RunnableC4070if implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23241a;

    /* renamed from: b */
    private final /* synthetic */ String f23242b;

    /* renamed from: c */
    private final /* synthetic */ String f23243c;

    /* renamed from: d */
    private final /* synthetic */ String f23244d;

    /* renamed from: e */
    private final /* synthetic */ zzm f23245e;

    /* renamed from: f */
    private final /* synthetic */ C4055hr f23246f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4070if(C4055hr hrVar, AtomicReference atomicReference, String str, String str2, String str3, zzm zzmVar) {
        this.f23246f = hrVar;
        this.f23241a = atomicReference;
        this.f23242b = str;
        this.f23243c = str2;
        this.f23244d = str3;
        this.f23245e = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        synchronized (this.f23241a) {
            try {
                doVar = this.f23246f.f23184b;
            } catch (RemoteException e) {
                this.f23246f.mo18276C_().m19035I_().m19011a("Failed to get conditional properties", C3952dw.m19028a(this.f23242b), this.f23243c, e);
                this.f23241a.set(Collections.emptyList());
                this.f23241a.notify();
            }
            if (doVar == null) {
                this.f23246f.mo18276C_().m19035I_().m19011a("Failed to get conditional properties", C3952dw.m19028a(this.f23242b), this.f23243c, this.f23244d);
                this.f23241a.set(Collections.emptyList());
                this.f23241a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f23242b)) {
                this.f23241a.set(doVar.mo18814a(this.f23243c, this.f23244d, this.f23245e));
            } else {
                this.f23241a.set(doVar.mo18813a(this.f23242b, this.f23243c, this.f23244d));
            }
            this.f23246f.m18693J();
            this.f23241a.notify();
        }
    }
}
