package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gy */
/* loaded from: classes.dex */
public final class RunnableC4035gy implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23138a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23139b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4035gy(C4019gi giVar, AtomicReference atomicReference) {
        this.f23139b = giVar;
        this.f23138a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23138a) {
            this.f23138a.set(Double.valueOf(this.f23139b.mo18278A_().m18409c(this.f23139b.mo18260c().m19053B(), C4132o.f23433O)));
            this.f23138a.notify();
        }
    }
}
