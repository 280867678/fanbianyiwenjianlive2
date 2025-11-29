package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzin f21803a;

    /* renamed from: b */
    public final /* synthetic */ zziv f21804b;

    public zzjc(zziv zzivVar, zzin zzinVar) {
        this.f21804b = zzivVar;
        this.f21803a = zzinVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21804b.f21771d;
        if (zzepVar == null) {
            this.f21804b.mo22086h().m22576s().m22567a("Failed to send current screen to service");
            return;
        }
        try {
            if (this.f21803a == null) {
                zzepVar.mo22367a(0L, (String) null, (String) null, this.f21804b.mo22088f().getPackageName());
            } else {
                zzepVar.mo22367a(this.f21803a.f21748c, this.f21803a.f21746a, this.f21803a.f21747b, this.f21804b.mo22088f().getPackageName());
            }
            this.f21804b.m22230J();
        } catch (RemoteException e) {
            this.f21804b.mo22086h().m22576s().m22566a("Failed to send current screen to the service", e);
        }
    }
}
