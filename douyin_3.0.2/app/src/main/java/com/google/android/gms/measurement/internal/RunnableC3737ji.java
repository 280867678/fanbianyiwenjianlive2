package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ji */
/* loaded from: classes.dex */
final class RunnableC3737ji implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3408lz f21289a;

    /* renamed from: b */
    private final /* synthetic */ String f21290b;

    /* renamed from: c */
    private final /* synthetic */ String f21291c;

    /* renamed from: d */
    private final /* synthetic */ boolean f21292d;

    /* renamed from: e */
    private final /* synthetic */ AppMeasurementDynamiteService f21293e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3737ji(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3408lz lzVar, String str, String str2, boolean z) {
        this.f21293e = appMeasurementDynamiteService;
        this.f21289a = lzVar;
        this.f21290b = str;
        this.f21291c = str2;
        this.f21292d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21293e.f20638a.m16311w().m16101a(this.f21289a, this.f21290b, this.f21291c, this.f21292d);
    }
}
