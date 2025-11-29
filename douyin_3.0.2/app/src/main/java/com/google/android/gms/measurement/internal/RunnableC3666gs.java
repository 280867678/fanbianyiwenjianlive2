package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gs */
/* loaded from: classes.dex */
public final class RunnableC3666gs implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ Bundle f21096a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21097b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3666gs(C3656gi giVar, Bundle bundle) {
        this.f21097b = giVar;
        this.f21096a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21097b.m16151d(this.f21096a);
    }
}
