package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.AbstractC3408lz;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ie */
/* loaded from: classes.dex */
public final class RunnableC3706ie implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f21210a;

    /* renamed from: b */
    private final /* synthetic */ String f21211b;

    /* renamed from: c */
    private final /* synthetic */ zzm f21212c;

    /* renamed from: d */
    private final /* synthetic */ AbstractC3408lz f21213d;

    /* renamed from: e */
    private final /* synthetic */ C3692hr f21214e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3706ie(C3692hr hrVar, String str, String str2, zzm zzmVar, AbstractC3408lz lzVar) {
        this.f21214e = hrVar;
        this.f21210a = str;
        this.f21211b = str2;
        this.f21212c = zzmVar;
        this.f21213d = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            doVar = this.f21214e.f21158b;
            if (doVar == null) {
                this.f21214e.mo15690D_().m16450J_().m16427a("Failed to get conditional properties", this.f21210a, this.f21211b);
                return;
            }
            arrayList = C3748js.m15879b(doVar.mo16229a(this.f21210a, this.f21211b, this.f21212c));
            this.f21214e.m16108J();
        } catch (RemoteException e) {
            this.f21214e.mo15690D_().m16450J_().m16426a("Failed to get conditional properties", this.f21210a, this.f21211b, e);
        } finally {
            this.f21214e.mo15688F_().m15905a(this.f21213d, arrayList);
        }
    }
}
