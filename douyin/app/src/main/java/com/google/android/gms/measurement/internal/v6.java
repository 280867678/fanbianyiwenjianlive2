package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class v6 implements Runnable {
    private final /* synthetic */ AtomicReference o0;
    private final /* synthetic */ i6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v6(i6 i6Var, AtomicReference atomicReference) {
        this.p0 = i6Var;
        this.o0 = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.o0) {
            this.o0.set(Integer.valueOf(this.p0.m().b(this.p0.p().B(), o.R)));
            this.o0.notify();
        }
    }
}
