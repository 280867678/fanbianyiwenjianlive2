package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzja implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzn f21797a;

    /* renamed from: b */
    public final /* synthetic */ zzw f21798b;

    /* renamed from: c */
    public final /* synthetic */ zziv f21799c;

    public zzja(zziv zzivVar, zzn zznVar, zzw zzwVar) {
        this.f21799c = zzivVar;
        this.f21797a = zznVar;
        this.f21798b = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        String str = null;
        try {
            if (!zzmb.m23010a() || !this.f21799c.m22337l().m21929a(zzat.f21153Ra) || this.f21799c.m22338k().m22470z().m22759e()) {
                zzepVar = this.f21799c.f21771d;
                if (zzepVar == null) {
                    this.f21799c.mo22086h().m22576s().m22567a("Failed to get app instance id");
                    return;
                }
                str = zzepVar.mo22345d(this.f21797a);
                if (str != null) {
                    this.f21799c.m22632o().m22299a(str);
                    this.f21799c.m22338k().f21440m.m22454a(str);
                }
                this.f21799c.m22230J();
                return;
            }
            this.f21799c.mo22086h().m22571x().m22567a("Analytics storage consent denied; will not get app instance id");
            this.f21799c.m22632o().m22299a(str);
            this.f21799c.m22338k().f21440m.m22454a(str);
        } catch (RemoteException e) {
            this.f21799c.mo22086h().m22576s().m22566a("Failed to get app instance id", e);
        } finally {
            this.f21799c.m22339j().m22013a(this.f21798b, str);
        }
    }
}
