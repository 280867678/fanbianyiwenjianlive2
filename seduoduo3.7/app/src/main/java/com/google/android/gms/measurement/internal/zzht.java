package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzht implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21677a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21678b;

    public zzht(zzhe zzheVar, AtomicReference atomicReference) {
        this.f21678b = zzheVar;
        this.f21677a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21677a) {
            this.f21677a.set(this.f21678b.m22337l().m21910k(this.f21678b.m22631p().m22622A()));
            this.f21677a.notify();
        }
    }
}
