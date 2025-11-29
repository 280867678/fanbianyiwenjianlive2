package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjd implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21805a;

    /* renamed from: b */
    public final /* synthetic */ zziv f21806b;

    public zzjd(zziv zzivVar, zzn zznVar) {
        this.f21806b = zzivVar;
        this.f21805a = zznVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21806b.f21771d;
        if (zzepVar == null) {
            this.f21806b.mo22086h().m22576s().m22567a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            zzepVar.mo22360a(this.f21805a);
            this.f21806b.m22628s().m22611C();
            this.f21806b.m22218a(zzepVar, (AbstractSafeParcelable) null, this.f21805a);
            this.f21806b.m22230J();
        } catch (RemoteException e) {
            this.f21806b.mo22086h().m22576s().m22566a("Failed to send app launch to the service", e);
        }
    }
}
