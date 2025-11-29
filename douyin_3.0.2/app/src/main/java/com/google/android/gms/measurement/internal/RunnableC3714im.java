package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.im */
/* loaded from: classes.dex */
final class RunnableC3714im implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ComponentName f21245a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC3712ik f21246b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3714im(ServiceConnectionC3712ik ikVar, ComponentName componentName) {
        this.f21246b = ikVar;
        this.f21245a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21246b.f21240a.m16105a(this.f21245a);
    }
}
