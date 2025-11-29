package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzho implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f21666a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21667b;

    public zzho(zzhe zzheVar, long j) {
        this.f21667b = zzheVar;
        this.f21666a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21667b.m22313a(this.f21666a, true);
        this.f21667b.m22630q().m22210a(new AtomicReference<>());
    }
}
