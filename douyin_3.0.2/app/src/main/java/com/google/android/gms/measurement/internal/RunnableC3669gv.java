package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gv */
/* loaded from: classes.dex */
public final class RunnableC3669gv implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21106a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21107b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3669gv(C3656gi giVar, AtomicReference atomicReference) {
        this.f21107b = giVar;
        this.f21106a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21106a) {
            this.f21106a.set(Integer.valueOf(this.f21107b.mo15692B_().m15827b(this.f21107b.mo15674c().m16468B(), C3769o.f21406N)));
            this.f21106a.notify();
        }
    }
}
