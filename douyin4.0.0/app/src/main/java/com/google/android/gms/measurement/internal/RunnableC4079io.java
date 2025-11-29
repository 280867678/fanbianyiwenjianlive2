package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.io */
/* loaded from: classes.dex */
final class RunnableC4079io implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ServiceConnectionC4075ik f23274a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4079io(ServiceConnectionC4075ik ikVar) {
        this.f23274a = ikVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4055hr hrVar = this.f23274a.f23266a;
        Context G_ = this.f23274a.f23266a.mo18272G_();
        this.f23274a.f23266a.mo18247z_();
        hrVar.m18690a(new ComponentName(G_, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
