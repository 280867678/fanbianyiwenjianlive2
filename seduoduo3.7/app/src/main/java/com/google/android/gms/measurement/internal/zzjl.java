package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjl implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21831a = true;

    /* renamed from: b */
    public final /* synthetic */ boolean f21832b;

    /* renamed from: c */
    public final /* synthetic */ zzw f21833c;

    /* renamed from: d */
    public final /* synthetic */ zzn f21834d;

    /* renamed from: e */
    public final /* synthetic */ zzw f21835e;

    /* renamed from: f */
    public final /* synthetic */ zziv f21836f;

    public zzjl(zziv zzivVar, boolean z, boolean z2, zzw zzwVar, zzn zznVar, zzw zzwVar2) {
        this.f21836f = zzivVar;
        this.f21832b = z2;
        this.f21833c = zzwVar;
        this.f21834d = zznVar;
        this.f21835e = zzwVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        zzepVar = this.f21836f.f21771d;
        if (zzepVar == null) {
            this.f21836f.mo22086h().m22576s().m22567a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        if (this.f21831a) {
            this.f21836f.m22218a(zzepVar, this.f21832b ? null : this.f21833c, this.f21834d);
        } else {
            try {
                if (TextUtils.isEmpty(this.f21835e.f22021a)) {
                    zzepVar.mo22356a(this.f21833c, this.f21834d);
                } else {
                    zzepVar.mo22357a(this.f21833c);
                }
            } catch (RemoteException e) {
                this.f21836f.mo22086h().m22576s().m22566a("Failed to send conditional user property to the service", e);
            }
        }
        this.f21836f.m22230J();
    }
}
