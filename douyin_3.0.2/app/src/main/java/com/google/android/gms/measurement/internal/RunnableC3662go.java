package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.go */
/* loaded from: classes.dex */
public final class RunnableC3662go implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21085a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21086b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3662go(C3656gi giVar, AtomicReference atomicReference) {
        this.f21086b = giVar;
        this.f21085a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21086b.mo15672d().m16090a(this.f21085a);
    }
}
