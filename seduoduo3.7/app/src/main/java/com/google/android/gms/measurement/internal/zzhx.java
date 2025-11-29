package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhx implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21692a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21693b;

    public zzhx(zzhe zzheVar, AtomicReference atomicReference) {
        this.f21693b = zzheVar;
        this.f21692a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21692a) {
            this.f21692a.set(Long.valueOf(this.f21693b.m22337l().m21926a(this.f21693b.m22631p().m22622A(), zzat.f21144N)));
            this.f21692a.notify();
        }
    }
}
