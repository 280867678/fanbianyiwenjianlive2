package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gp */
/* loaded from: classes.dex */
public final class RunnableC3663gp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Bundle f21087a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21088b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3663gp(C3656gi giVar, Bundle bundle) {
        this.f21088b = giVar;
        this.f21087a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21088b.m16155c(this.f21087a);
    }
}
