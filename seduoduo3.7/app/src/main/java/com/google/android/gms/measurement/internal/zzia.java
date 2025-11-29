package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzia implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzad f21703a;

    /* renamed from: b */
    public final /* synthetic */ int f21704b;

    /* renamed from: c */
    public final /* synthetic */ long f21705c;

    /* renamed from: d */
    public final /* synthetic */ boolean f21706d;

    /* renamed from: e */
    public final /* synthetic */ zzhe f21707e;

    public zzia(zzhe zzheVar, zzad zzadVar, int i, long j, boolean z) {
        this.f21707e = zzheVar;
        this.f21703a = zzadVar;
        this.f21704b = i;
        this.f21705c = j;
        this.f21706d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21707e.m22310a(this.f21703a);
        this.f21707e.m22308a(this.f21703a, this.f21704b, this.f21705c, false, this.f21706d);
    }
}
