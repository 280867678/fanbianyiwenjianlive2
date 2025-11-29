package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zb;

/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.2.0 */
/* loaded from: classes.dex */
final class h8 implements Runnable {
    private final /* synthetic */ zb o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ String q0;
    private final /* synthetic */ AppMeasurementDynamiteService r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h8(AppMeasurementDynamiteService appMeasurementDynamiteService, zb zbVar, String str, String str2) {
        this.r0 = appMeasurementDynamiteService;
        this.o0 = zbVar;
        this.p0 = str;
        this.q0 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r0.f6413d.E().a(this.o0, this.p0, this.q0);
    }
}
