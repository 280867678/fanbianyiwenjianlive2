package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.im */
/* loaded from: classes.dex */
final class RunnableC4077im implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ComponentName f23271a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC4075ik f23272b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4077im(ServiceConnectionC4075ik ikVar, ComponentName componentName) {
        this.f23272b = ikVar;
        this.f23271a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23272b.f23266a.m18690a(this.f23271a);
    }
}
