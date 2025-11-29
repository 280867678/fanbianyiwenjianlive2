package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gk */
/* loaded from: classes.dex */
public final class RunnableC3658gk implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21073a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21074b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3658gk(C3656gi giVar, AtomicReference atomicReference) {
        this.f21074b = giVar;
        this.f21073a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21073a) {
            this.f21073a.set(Boolean.valueOf(this.f21074b.mo15692B_().m15815g(this.f21074b.mo15674c().m16468B())));
            this.f21073a.notify();
        }
    }
}
