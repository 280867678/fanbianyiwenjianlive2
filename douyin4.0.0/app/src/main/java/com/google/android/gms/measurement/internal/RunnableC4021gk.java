package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gk */
/* loaded from: classes.dex */
public final class RunnableC4021gk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23099a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23100b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4021gk(C4019gi giVar, AtomicReference atomicReference) {
        this.f23100b = giVar;
        this.f23099a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23099a) {
            this.f23099a.set(Boolean.valueOf(this.f23100b.mo18278A_().m18400g(this.f23100b.mo18260c().m19053B())));
            this.f23099a.notify();
        }
    }
}
