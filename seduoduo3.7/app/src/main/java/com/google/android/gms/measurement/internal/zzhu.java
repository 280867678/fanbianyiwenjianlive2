package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhu implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21679a;

    /* renamed from: b */
    public final /* synthetic */ String f21680b;

    /* renamed from: c */
    public final /* synthetic */ String f21681c;

    /* renamed from: d */
    public final /* synthetic */ String f21682d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21683e;

    /* renamed from: f */
    public final /* synthetic */ zzhe f21684f;

    public zzhu(zzhe zzheVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f21684f = zzheVar;
        this.f21679a = atomicReference;
        this.f21680b = str;
        this.f21681c = str2;
        this.f21682d = str3;
        this.f21683e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21684f.f21601a.m22405D().m22208a(this.f21679a, this.f21680b, this.f21681c, this.f21682d, this.f21683e);
    }
}
