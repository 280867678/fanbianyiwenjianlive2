package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gv */
/* loaded from: classes.dex */
public final class RunnableC4032gv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23132a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23133b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4032gv(C4019gi giVar, AtomicReference atomicReference) {
        this.f23133b = giVar;
        this.f23132a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23132a) {
            this.f23132a.set(Integer.valueOf(this.f23133b.mo18278A_().m18412b(this.f23133b.mo18260c().m19053B(), C4132o.f23432N)));
            this.f23132a.notify();
        }
    }
}
