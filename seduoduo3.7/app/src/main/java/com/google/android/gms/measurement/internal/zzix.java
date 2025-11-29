package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzix implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21781a;

    /* renamed from: b */
    public final /* synthetic */ String f21782b;

    /* renamed from: c */
    public final /* synthetic */ boolean f21783c;

    /* renamed from: d */
    public final /* synthetic */ zzn f21784d;

    /* renamed from: e */
    public final /* synthetic */ zzw f21785e;

    /* renamed from: f */
    public final /* synthetic */ zziv f21786f;

    public zzix(zziv zzivVar, String str, String str2, boolean z, zzn zznVar, zzw zzwVar) {
        this.f21786f = zzivVar;
        this.f21781a = str;
        this.f21782b = str2;
        this.f21783c = z;
        this.f21784d = zznVar;
        this.f21785e = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        Bundle bundle = new Bundle();
        try {
            zzepVar = this.f21786f.f21771d;
            if (zzepVar == null) {
                this.f21786f.mo22086h().m22576s().m22565a("Failed to get user properties; not connected to service", this.f21781a, this.f21782b);
                return;
            }
            bundle = zzkx.m21987a(zzepVar.mo22351a(this.f21781a, this.f21782b, this.f21783c, this.f21784d));
            this.f21786f.m22230J();
        } catch (RemoteException e) {
            this.f21786f.mo22086h().m22576s().m22565a("Failed to get user properties; remote exception", this.f21781a, e);
        } finally {
            this.f21786f.m22339j().m22014a(this.f21785e, bundle);
        }
    }
}
