package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gw */
/* loaded from: classes.dex */
public final class RunnableC3670gw implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21108a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21109b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3670gw(C3656gi giVar, AtomicReference atomicReference) {
        this.f21109b = giVar;
        this.f21108a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21108a) {
            this.f21108a.set(Long.valueOf(this.f21109b.mo15692B_().m15831a(this.f21109b.mo15674c().m16468B(), C3769o.f21405M)));
            this.f21108a.notify();
        }
    }
}
