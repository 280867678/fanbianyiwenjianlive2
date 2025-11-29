package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gu */
/* loaded from: classes.dex */
public final class RunnableC4031gu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23130a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23131b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4031gu(C4019gi giVar, AtomicReference atomicReference) {
        this.f23131b = giVar;
        this.f23130a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23130a) {
            this.f23130a.set(this.f23131b.mo18278A_().m18399h(this.f23131b.mo18260c().m19053B()));
            this.f23130a.notify();
        }
    }
}
