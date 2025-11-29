package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gs */
/* loaded from: classes.dex */
public final class RunnableC4029gs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Bundle f23122a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23123b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4029gs(C4019gi giVar, Bundle bundle) {
        this.f23123b = giVar;
        this.f23122a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23123b.m18736d(this.f23122a);
    }
}
