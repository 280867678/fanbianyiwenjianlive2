package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class j6 implements Runnable {
    private final /* synthetic */ String o0;
    private final /* synthetic */ String p0;
    private final /* synthetic */ long q0;
    private final /* synthetic */ Bundle r0;
    private final /* synthetic */ boolean s0;
    private final /* synthetic */ boolean t0;
    private final /* synthetic */ boolean u0;
    private final /* synthetic */ String v0;
    private final /* synthetic */ i6 w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j6(i6 i6Var, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.w0 = i6Var;
        this.o0 = str;
        this.p0 = str2;
        this.q0 = j;
        this.r0 = bundle;
        this.s0 = z;
        this.t0 = z2;
        this.u0 = z3;
        this.v0 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.w0.a(this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0);
    }
}
