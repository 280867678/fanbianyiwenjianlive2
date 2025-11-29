package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
/* loaded from: classes.dex */
public final class zzl implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21963a;

    /* renamed from: b */
    public final /* synthetic */ String f21964b;

    /* renamed from: c */
    public final /* synthetic */ String f21965c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f21966d;

    public zzl(AppMeasurementDynamiteService appMeasurementDynamiteService, zzw zzwVar, String str, String str2) {
        this.f21966d = appMeasurementDynamiteService;
        this.f21963a = zzwVar;
        this.f21964b = str;
        this.f21965c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21966d.f21052a.m22405D().m22222a(this.f21963a, this.f21964b, this.f21965c);
    }
}
