package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhj implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21646a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21647b;

    public zzhj(zzhe zzheVar, AtomicReference atomicReference) {
        this.f21647b = zzheVar;
        this.f21646a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21646a) {
            this.f21646a.set(Boolean.valueOf(this.f21647b.m22337l().m21911j(this.f21647b.m22631p().m22622A())));
            this.f21646a.notify();
        }
    }
}
