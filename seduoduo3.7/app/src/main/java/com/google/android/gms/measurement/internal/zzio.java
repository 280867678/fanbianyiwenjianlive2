package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzio implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzin f21752a;

    /* renamed from: b */
    public final /* synthetic */ zzin f21753b;

    /* renamed from: c */
    public final /* synthetic */ long f21754c;

    /* renamed from: d */
    public final /* synthetic */ boolean f21755d;

    /* renamed from: e */
    public final /* synthetic */ zzim f21756e;

    public zzio(zzim zzimVar, zzin zzinVar, zzin zzinVar2, long j, boolean z) {
        this.f21756e = zzimVar;
        this.f21752a = zzinVar;
        this.f21753b = zzinVar2;
        this.f21754c = j;
        this.f21755d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21756e.m22248a(this.f21752a, this.f21753b, this.f21754c, this.f21755d, (Bundle) null);
    }
}
