package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjf implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f21808a;

    /* renamed from: b */
    public final /* synthetic */ zzn f21809b;

    /* renamed from: c */
    public final /* synthetic */ zziv f21810c;

    public zzjf(zziv zzivVar, Bundle bundle, zzn zznVar) {
        this.f21810c = zzivVar;
        this.f21808a = bundle;
        this.f21809b = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21810c.f21771d;
        if (zzepVar == null) {
            this.f21810c.mo22086h().m22576s().m22567a("Failed to send default event parameters to service");
            return;
        }
        try {
            zzepVar.mo22366a(this.f21808a, this.f21809b);
        } catch (RemoteException e) {
            this.f21810c.mo22086h().m22576s().m22566a("Failed to send default event parameters to service", e);
        }
    }
}
