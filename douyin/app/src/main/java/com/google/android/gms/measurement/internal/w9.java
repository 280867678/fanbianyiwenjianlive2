package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zb;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* loaded from: classes.dex */
final class w9 implements Runnable {
    private final /* synthetic */ zb o0;
    private final /* synthetic */ AppMeasurementDynamiteService p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w9(AppMeasurementDynamiteService appMeasurementDynamiteService, zb zbVar) {
        this.p0 = appMeasurementDynamiteService;
        this.o0 = zbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.f6413d.v().a(this.o0, this.p0.f6413d.d());
    }
}
