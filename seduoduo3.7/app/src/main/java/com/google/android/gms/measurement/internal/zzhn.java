package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhn implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21657a;

    /* renamed from: b */
    public final /* synthetic */ String f21658b;

    /* renamed from: c */
    public final /* synthetic */ long f21659c;

    /* renamed from: d */
    public final /* synthetic */ Bundle f21660d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21661e;

    /* renamed from: f */
    public final /* synthetic */ boolean f21662f;

    /* renamed from: g */
    public final /* synthetic */ boolean f21663g;

    /* renamed from: h */
    public final /* synthetic */ String f21664h;

    /* renamed from: i */
    public final /* synthetic */ zzhe f21665i;

    public zzhn(zzhe zzheVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.f21665i = zzheVar;
        this.f21657a = str;
        this.f21658b = str2;
        this.f21659c = j;
        this.f21660d = bundle;
        this.f21661e = z;
        this.f21662f = z2;
        this.f21663g = z3;
        this.f21664h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21665i.m22296a(this.f21657a, this.f21658b, this.f21659c, this.f21660d, this.f21661e, this.f21662f, this.f21663g, this.f21664h);
    }
}
