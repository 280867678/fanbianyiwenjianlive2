package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ii */
/* loaded from: classes.dex */
public final class RunnableC3710ii implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21231a;

    /* renamed from: b */
    private final /* synthetic */ String f21232b;

    /* renamed from: c */
    private final /* synthetic */ String f21233c;

    /* renamed from: d */
    private final /* synthetic */ String f21234d;

    /* renamed from: e */
    private final /* synthetic */ boolean f21235e;

    /* renamed from: f */
    private final /* synthetic */ zzm f21236f;

    /* renamed from: g */
    private final /* synthetic */ C3692hr f21237g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3710ii(C3692hr hrVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z, zzm zzmVar) {
        this.f21237g = hrVar;
        this.f21231a = atomicReference;
        this.f21232b = str;
        this.f21233c = str2;
        this.f21234d = str3;
        this.f21235e = z;
        this.f21236f = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        synchronized (this.f21231a) {
            try {
                doVar = this.f21237g.f21158b;
            } catch (RemoteException e) {
                this.f21237g.mo15690D_().m16450J_().m16426a("Failed to get user properties", C3589dw.m16443a(this.f21232b), this.f21233c, e);
                this.f21231a.set(Collections.emptyList());
                this.f21231a.notify();
            }
            if (doVar == null) {
                this.f21237g.mo15690D_().m16450J_().m16426a("Failed to get user properties", C3589dw.m16443a(this.f21232b), this.f21233c, this.f21234d);
                this.f21231a.set(Collections.emptyList());
                this.f21231a.notify();
                return;
            }
            if (TextUtils.isEmpty(this.f21232b)) {
                this.f21231a.set(doVar.mo16226a(this.f21233c, this.f21234d, this.f21235e, this.f21236f));
            } else {
                this.f21231a.set(doVar.mo16227a(this.f21232b, this.f21233c, this.f21234d, this.f21235e));
            }
            this.f21237g.m16108J();
            this.f21231a.notify();
        }
    }
}
