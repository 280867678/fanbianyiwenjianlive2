package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hg */
/* loaded from: classes.dex */
final class RunnableC4044hg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3771lz f23152a;

    /* renamed from: b */
    private final /* synthetic */ AppMeasurementDynamiteService f23153b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4044hg(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3771lz lzVar) {
        this.f23153b = appMeasurementDynamiteService;
        this.f23152a = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23153b.f22664a.m18896w().m18689a(this.f23152a);
    }
}
