package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhw implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21690a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21691b;

    public zzhw(zzhe zzheVar, AtomicReference atomicReference) {
        this.f21691b = zzheVar;
        this.f21690a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21690a) {
            this.f21690a.set(Integer.valueOf(this.f21691b.m22337l().m21922b(this.f21691b.m22631p().m22622A(), zzat.f21146O)));
            this.f21690a.notify();
        }
    }
}
