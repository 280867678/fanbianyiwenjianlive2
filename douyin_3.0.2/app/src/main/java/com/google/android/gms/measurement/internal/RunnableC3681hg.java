package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3408lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hg */
/* loaded from: classes.dex */
final class RunnableC3681hg implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3408lz f21126a;

    /* renamed from: b */
    private final /* synthetic */ AppMeasurementDynamiteService f21127b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3681hg(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3408lz lzVar) {
        this.f21127b = appMeasurementDynamiteService;
        this.f21126a = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21127b.f20638a.m16311w().m16104a(this.f21126a);
    }
}
