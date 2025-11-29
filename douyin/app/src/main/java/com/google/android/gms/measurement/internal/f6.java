package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zb;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* loaded from: classes.dex */
final class f6 implements Runnable {
    private final /* synthetic */ zb o0;
    private final /* synthetic */ zzan p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ AppMeasurementDynamiteService r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f6(AppMeasurementDynamiteService appMeasurementDynamiteService, zb zbVar, zzan zzanVar, String str) {
        this.r0 = appMeasurementDynamiteService;
        this.o0 = zbVar;
        this.p0 = zzanVar;
        this.q0 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r0.f6413d.E().a(this.o0, this.p0, this.q0);
    }
}
