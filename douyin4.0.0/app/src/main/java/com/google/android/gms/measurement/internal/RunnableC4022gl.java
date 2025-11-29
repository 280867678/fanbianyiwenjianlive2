package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gl */
/* loaded from: classes.dex */
public final class RunnableC4022gl implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23101a;

    /* renamed from: b */
    private final /* synthetic */ boolean f23102b;

    /* renamed from: c */
    private final /* synthetic */ C4019gi f23103c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4022gl(C4019gi giVar, AtomicReference atomicReference, boolean z) {
        this.f23103c = giVar;
        this.f23101a = atomicReference;
        this.f23102b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23103c.mo18258d().m18672a(this.f23101a, this.f23102b);
    }
}
