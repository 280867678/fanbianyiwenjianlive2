package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhv implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f21685a;

    /* renamed from: b */
    public final /* synthetic */ String f21686b;

    /* renamed from: c */
    public final /* synthetic */ String f21687c;

    /* renamed from: d */
    public final /* synthetic */ String f21688d;

    /* renamed from: e */
    public final /* synthetic */ zzhe f21689e;

    public zzhv(zzhe zzheVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f21689e = zzheVar;
        this.f21685a = atomicReference;
        this.f21686b = str;
        this.f21687c = str2;
        this.f21688d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21689e.f21601a.m22405D().m22209a(this.f21685a, this.f21686b, this.f21687c, this.f21688d);
    }
}
