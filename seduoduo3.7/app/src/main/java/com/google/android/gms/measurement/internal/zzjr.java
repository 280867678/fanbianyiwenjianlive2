package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjr implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ComponentName f21856a;

    /* renamed from: b */
    public final /* synthetic */ zzjp f21857b;

    public zzjr(zzjp zzjpVar, ComponentName componentName) {
        this.f21857b = zzjpVar;
        this.f21856a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21857b.f21853c.m22226a(this.f21856a);
    }
}
