package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
/* loaded from: classes.dex */
public final class zzk implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21873a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f21874b;

    public zzk(AppMeasurementDynamiteService appMeasurementDynamiteService, zzw zzwVar) {
        this.f21874b = appMeasurementDynamiteService;
        this.f21873a = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21874b.f21052a.m22373u().m22011a(this.f21873a, this.f21874b.f21052a.m22401H());
    }
}
