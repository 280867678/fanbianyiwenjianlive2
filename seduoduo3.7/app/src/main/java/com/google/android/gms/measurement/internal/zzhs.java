package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhs implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f21675a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21676b;

    public zzhs(zzhe zzheVar, Bundle bundle) {
        this.f21676b = zzheVar;
        this.f21675a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21676b.m22275d(this.f21675a);
    }
}
