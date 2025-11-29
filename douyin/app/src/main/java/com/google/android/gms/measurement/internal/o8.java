package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class o8 implements Runnable {
    private final /* synthetic */ k8 o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o8(k8 k8Var) {
        this.o0 = k8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r7 r7Var = this.o0.q0;
        Context f = r7Var.f();
        this.o0.q0.q();
        r7Var.a(new ComponentName(f, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
