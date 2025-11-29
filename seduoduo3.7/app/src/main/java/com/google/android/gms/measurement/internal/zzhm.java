package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhm implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21652a;

    /* renamed from: b */
    public final /* synthetic */ String f21653b;

    /* renamed from: c */
    public final /* synthetic */ Object f21654c;

    /* renamed from: d */
    public final /* synthetic */ long f21655d;

    /* renamed from: e */
    public final /* synthetic */ zzhe f21656e;

    public zzhm(zzhe zzheVar, String str, String str2, Object obj, long j) {
        this.f21656e = zzheVar;
        this.f21652a = str;
        this.f21653b = str2;
        this.f21654c = obj;
        this.f21655d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21656e.m22292a(this.f21652a, this.f21653b, this.f21654c, this.f21655d);
    }
}
