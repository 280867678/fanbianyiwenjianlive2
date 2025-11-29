package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzw;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.5.0 */
/* loaded from: classes.dex */
public final class zzi implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzw f21698a;

    /* renamed from: b */
    public final /* synthetic */ String f21699b;

    /* renamed from: c */
    public final /* synthetic */ String f21700c;

    /* renamed from: d */
    public final /* synthetic */ boolean f21701d;

    /* renamed from: e */
    public final /* synthetic */ AppMeasurementDynamiteService f21702e;

    public zzi(AppMeasurementDynamiteService appMeasurementDynamiteService, zzw zzwVar, String str, String str2, boolean z) {
        this.f21702e = appMeasurementDynamiteService;
        this.f21698a = zzwVar;
        this.f21699b = str;
        this.f21700c = str2;
        this.f21701d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21702e.f21052a.m22405D().m22221a(this.f21698a, this.f21699b, this.f21700c, this.f21701d);
    }
}
