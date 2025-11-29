package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gp */
/* loaded from: classes.dex */
public final class RunnableC4026gp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Bundle f23113a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23114b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4026gp(C4019gi giVar, Bundle bundle) {
        this.f23114b = giVar;
        this.f23113a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23114b.m18740c(this.f23113a);
    }
}
