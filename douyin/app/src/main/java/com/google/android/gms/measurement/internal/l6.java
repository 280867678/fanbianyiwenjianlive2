package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class l6 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ boolean p0;
    private final /* synthetic */ i6 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l6(i6 i6Var, AtomicReference atomicReference, boolean z) {
        this.q0 = i6Var;
        this.o0 = atomicReference;
        this.p0 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q0.r().a(this.o0, this.p0);
    }
}
