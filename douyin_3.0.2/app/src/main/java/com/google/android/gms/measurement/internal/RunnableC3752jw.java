package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jw */
/* loaded from: classes.dex */
final class RunnableC3752jw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3408lz f21345a;

    /* renamed from: b */
    private final /* synthetic */ AppMeasurementDynamiteService f21346b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3752jw(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3408lz lzVar) {
        this.f21346b = appMeasurementDynamiteService;
        this.f21345a = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21346b.f20638a.m16320i().m15904a(this.f21345a, this.f21346b.f20638a.m16349A());
    }
}
