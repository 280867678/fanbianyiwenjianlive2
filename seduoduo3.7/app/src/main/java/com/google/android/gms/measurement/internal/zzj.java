package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
/* loaded from: classes.dex */
public final class zzj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21793a;

    /* renamed from: b */
    public final /* synthetic */ zzar f21794b;

    /* renamed from: c */
    public final /* synthetic */ String f21795c;

    /* renamed from: d */
    public final /* synthetic */ AppMeasurementDynamiteService f21796d;

    public zzj(AppMeasurementDynamiteService appMeasurementDynamiteService, zzw zzwVar, zzar zzarVar, String str) {
        this.f21796d = appMeasurementDynamiteService;
        this.f21793a = zzwVar;
        this.f21794b = zzarVar;
        this.f21795c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21796d.f21052a.m22405D().m22223a(this.f21793a, this.f21794b, this.f21795c);
    }
}
