package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ii */
/* loaded from: classes.dex */
public final class RunnableC4073ii implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23257a;

    /* renamed from: b */
    private final /* synthetic */ String f23258b;

    /* renamed from: c */
    private final /* synthetic */ String f23259c;

    /* renamed from: d */
    private final /* synthetic */ String f23260d;

    /* renamed from: e */
    private final /* synthetic */ boolean f23261e;

    /* renamed from: f */
    private final /* synthetic */ zzm f23262f;

    /* renamed from: g */
    private final /* synthetic */ C4055hr f23263g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4073ii(C4055hr hrVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z, zzm zzmVar) {
        this.f23263g = hrVar;
        this.f23257a = atomicReference;
        this.f23258b = str;
        this.f23259c = str2;
        this.f23260d = str3;
        this.f23261e = z;
        this.f23262f = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        synchronized (this.f23257a) {
            try {
                doVar = this.f23263g.f23184b;
            } catch (RemoteException e) {
                this.f23263g.mo18276C_().m19035I_().m19011a("Failed to get user properties", C3952dw.m19028a(this.f23258b), this.f23259c, e);
                this.f23257a.set(Collections.emptyList());
                this.f23257a.notify();
            }
            if (doVar == null) {
                this.f23263g.mo18276C_().m19035I_().m19011a("Failed to get user properties", C3952dw.m19028a(this.f23258b), this.f23259c, this.f23260d);
                this.f23257a.set(Collections.emptyList());
                this.f23257a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f23258b)) {
                this.f23257a.set(doVar.mo18811a(this.f23259c, this.f23260d, this.f23261e, this.f23262f));
            } else {
                this.f23257a.set(doVar.mo18812a(this.f23258b, this.f23259c, this.f23260d, this.f23261e));
            }
            this.f23263g.m18693J();
            this.f23257a.notify();
        }
    }
}
