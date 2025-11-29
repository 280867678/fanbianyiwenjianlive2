package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gl */
/* loaded from: classes.dex */
public final class RunnableC3659gl implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f21075a;

    /* renamed from: b */
    private final /* synthetic */ boolean f21076b;

    /* renamed from: c */
    private final /* synthetic */ C3656gi f21077c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3659gl(C3656gi giVar, AtomicReference atomicReference, boolean z) {
        this.f21077c = giVar;
        this.f21075a = atomicReference;
        this.f21076b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21077c.mo15672d().m16087a(this.f21075a, this.f21076b);
    }
}
