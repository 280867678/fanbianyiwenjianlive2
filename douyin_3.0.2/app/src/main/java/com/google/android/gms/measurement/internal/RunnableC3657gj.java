package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gj */
/* loaded from: classes.dex */
public final class RunnableC3657gj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f21064a;

    /* renamed from: b */
    private final /* synthetic */ String f21065b;

    /* renamed from: c */
    private final /* synthetic */ long f21066c;

    /* renamed from: d */
    private final /* synthetic */ Bundle f21067d;

    /* renamed from: e */
    private final /* synthetic */ boolean f21068e;

    /* renamed from: f */
    private final /* synthetic */ boolean f21069f;

    /* renamed from: g */
    private final /* synthetic */ boolean f21070g;

    /* renamed from: h */
    private final /* synthetic */ String f21071h;

    /* renamed from: i */
    private final /* synthetic */ C3656gi f21072i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3657gj(C3656gi giVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.f21072i = giVar;
        this.f21064a = str;
        this.f21065b = str2;
        this.f21066c = j;
        this.f21067d = bundle;
        this.f21068e = z;
        this.f21069f = z2;
        this.f21070g = z3;
        this.f21071h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21072i.m16180a(this.f21064a, this.f21065b, this.f21066c, this.f21067d, this.f21068e, this.f21069f, this.f21070g, this.f21071h);
    }
}
