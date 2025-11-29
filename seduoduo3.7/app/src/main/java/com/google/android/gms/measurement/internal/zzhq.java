package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f21671a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21672b;

    public zzhq(zzhe zzheVar, Bundle bundle) {
        this.f21672b = zzheVar;
        this.f21671a = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21672b.m22277c(this.f21671a);
    }
}
