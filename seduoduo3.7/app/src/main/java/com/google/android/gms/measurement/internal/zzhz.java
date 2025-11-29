package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhz implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21696a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21697b;

    public zzhz(zzhe zzheVar, AtomicReference atomicReference) {
        this.f21697b = zzheVar;
        this.f21696a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21696a) {
            this.f21696a.set(Double.valueOf(this.f21697b.m22337l().m21920c(this.f21697b.m22631p().m22622A(), zzat.f21148P)));
            this.f21696a.notify();
        }
    }
}
