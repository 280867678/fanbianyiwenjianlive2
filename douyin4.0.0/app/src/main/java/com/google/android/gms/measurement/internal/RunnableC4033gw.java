package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gw */
/* loaded from: classes.dex */
public final class RunnableC4033gw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23134a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23135b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4033gw(C4019gi giVar, AtomicReference atomicReference) {
        this.f23135b = giVar;
        this.f23134a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23134a) {
            this.f23134a.set(Long.valueOf(this.f23135b.mo18278A_().m18416a(this.f23135b.mo18260c().m19053B(), C4132o.f23431M)));
            this.f23134a.notify();
        }
    }
}
