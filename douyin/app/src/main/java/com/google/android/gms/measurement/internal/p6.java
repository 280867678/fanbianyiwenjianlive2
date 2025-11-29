package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class p6 implements Runnable {
    private final /* synthetic */ Bundle o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p6(i6 i6Var, Bundle bundle) {
        this.p0 = i6Var;
        this.o0 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.c(this.o0);
    }
}
