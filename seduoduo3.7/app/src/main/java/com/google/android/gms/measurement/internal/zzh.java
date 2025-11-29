package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
/* loaded from: classes.dex */
public final class zzh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21612a;

    /* renamed from: b */
    public final /* synthetic */ AppMeasurementDynamiteService f21613b;

    public zzh(AppMeasurementDynamiteService appMeasurementDynamiteService, zzw zzwVar) {
        this.f21613b = appMeasurementDynamiteService;
        this.f21612a = zzwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21613b.f21052a.m22405D().m22224a(this.f21612a);
    }
}
