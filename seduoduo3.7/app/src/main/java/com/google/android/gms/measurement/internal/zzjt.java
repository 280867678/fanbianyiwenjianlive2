package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjt implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzjp f21859a;

    public zzjt(zzjp zzjpVar) {
        this.f21859a = zzjpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zziv zzivVar = this.f21859a.f21853c;
        zzivVar.m22226a(new ComponentName(zzivVar.mo22088f(), "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
