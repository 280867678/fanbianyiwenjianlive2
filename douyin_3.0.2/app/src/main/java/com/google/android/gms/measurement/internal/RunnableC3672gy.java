package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gy */
/* loaded from: classes.dex */
public final class RunnableC3672gy implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21112a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21113b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3672gy(C3656gi giVar, AtomicReference atomicReference) {
        this.f21113b = giVar;
        this.f21112a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21112a) {
            this.f21112a.set(Double.valueOf(this.f21113b.mo15692B_().m15824c(this.f21113b.mo15674c().m16468B(), C3769o.f21407O)));
            this.f21112a.notify();
        }
    }
}
