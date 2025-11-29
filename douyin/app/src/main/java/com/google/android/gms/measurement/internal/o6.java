package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class o6 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o6(i6 i6Var, AtomicReference atomicReference) {
        this.p0 = i6Var;
        this.o0 = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.p0.r().a(this.o0);
    }
}
