package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzar f21813a;

    /* renamed from: b */
    public final /* synthetic */ String f21814b;

    /* renamed from: c */
    public final /* synthetic */ zzw f21815c;

    /* renamed from: d */
    public final /* synthetic */ zziv f21816d;

    public zzjh(zziv zzivVar, zzar zzarVar, String str, zzw zzwVar) {
        this.f21816d = zzivVar;
        this.f21813a = zzarVar;
        this.f21814b = str;
        this.f21815c = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzep zzepVar;
        byte[] bArr = null;
        try {
            zzepVar = this.f21816d.f21771d;
            if (zzepVar == null) {
                this.f21816d.mo22086h().m22576s().m22567a("Discarding data. Failed to send event to service to bundle");
                return;
            }
            bArr = zzepVar.mo22364a(this.f21813a, this.f21814b);
            this.f21816d.m22230J();
        } catch (RemoteException e) {
            this.f21816d.mo22086h().m22576s().m22566a("Failed to send event to the service to bundle", e);
        } finally {
            this.f21816d.m22339j().m22010a(this.f21815c, bArr);
        }
    }
}
