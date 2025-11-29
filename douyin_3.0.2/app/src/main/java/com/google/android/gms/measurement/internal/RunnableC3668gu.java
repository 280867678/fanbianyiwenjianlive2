package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gu */
/* loaded from: classes.dex */
public final class RunnableC3668gu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21104a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21105b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3668gu(C3656gi giVar, AtomicReference atomicReference) {
        this.f21105b = giVar;
        this.f21104a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21104a) {
            this.f21104a.set(this.f21105b.mo15692B_().m15814h(this.f21105b.mo15674c().m16468B()));
            this.f21104a.notify();
        }
    }
}
