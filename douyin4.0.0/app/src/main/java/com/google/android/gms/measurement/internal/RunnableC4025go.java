package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.go */
/* loaded from: classes.dex */
public final class RunnableC4025go implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AtomicReference f23111a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23112b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4025go(C4019gi giVar, AtomicReference atomicReference) {
        this.f23112b = giVar;
        this.f23111a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23112b.mo18258d().m18675a(this.f23111a);
    }
}
