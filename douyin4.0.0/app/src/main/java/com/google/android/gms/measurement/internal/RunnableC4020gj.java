package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gj */
/* loaded from: classes.dex */
public final class RunnableC4020gj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ String f23090a;

    /* renamed from: b */
    private final /* synthetic */ String f23091b;

    /* renamed from: c */
    private final /* synthetic */ long f23092c;

    /* renamed from: d */
    private final /* synthetic */ Bundle f23093d;

    /* renamed from: e */
    private final /* synthetic */ boolean f23094e;

    /* renamed from: f */
    private final /* synthetic */ boolean f23095f;

    /* renamed from: g */
    private final /* synthetic */ boolean f23096g;

    /* renamed from: h */
    private final /* synthetic */ String f23097h;

    /* renamed from: i */
    private final /* synthetic */ C4019gi f23098i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4020gj(C4019gi giVar, String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.f23098i = giVar;
        this.f23090a = str;
        this.f23091b = str2;
        this.f23092c = j;
        this.f23093d = bundle;
        this.f23094e = z;
        this.f23095f = z2;
        this.f23096g = z3;
        this.f23097h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23098i.m18765a(this.f23090a, this.f23091b, this.f23092c, this.f23093d, this.f23094e, this.f23095f, this.f23096g, this.f23097h);
    }
}
