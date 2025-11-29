package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.AbstractC3771lz;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jw */
/* loaded from: classes.dex */
final class RunnableC4115jw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3771lz f23371a;

    /* renamed from: b */
    private final /* synthetic */ AppMeasurementDynamiteService f23372b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4115jw(AppMeasurementDynamiteService appMeasurementDynamiteService, AbstractC3771lz lzVar) {
        this.f23372b = appMeasurementDynamiteService;
        this.f23371a = lzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23372b.f22664a.m18905i().m18489a(this.f23371a, this.f23372b.f22664a.m18934A());
    }
}
