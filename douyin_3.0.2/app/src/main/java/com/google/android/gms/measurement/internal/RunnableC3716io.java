package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.io */
/* loaded from: classes.dex */
final class RunnableC3716io implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ServiceConnectionC3712ik f21248a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3716io(ServiceConnectionC3712ik ikVar) {
        this.f21248a = ikVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3692hr hrVar = this.f21248a.f21240a;
        Context H_ = this.f21248a.f21240a.mo15686H_();
        this.f21248a.f21240a.mo15693A_();
        hrVar.m16105a(new ComponentName(H_, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
