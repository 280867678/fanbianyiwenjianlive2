package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzip implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f21757a;

    /* renamed from: b */
    public final /* synthetic */ zzin f21758b;

    /* renamed from: c */
    public final /* synthetic */ zzin f21759c;

    /* renamed from: d */
    public final /* synthetic */ long f21760d;

    /* renamed from: e */
    public final /* synthetic */ zzim f21761e;

    public zzip(zzim zzimVar, Bundle bundle, zzin zzinVar, zzin zzinVar2, long j) {
        this.f21761e = zzimVar;
        this.f21757a = bundle;
        this.f21758b = zzinVar;
        this.f21759c = zzinVar2;
        this.f21760d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21761e.m22255a(this.f21757a, this.f21758b, this.f21759c, this.f21760d);
    }
}
