package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzib implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzad f21708a;

    /* renamed from: b */
    public final /* synthetic */ long f21709b;

    /* renamed from: c */
    public final /* synthetic */ int f21710c;

    /* renamed from: d */
    public final /* synthetic */ long f21711d;

    /* renamed from: e */
    public final /* synthetic */ boolean f21712e;

    /* renamed from: f */
    public final /* synthetic */ zzhe f21713f;

    public zzib(zzhe zzheVar, zzad zzadVar, long j, int i, long j2, boolean z) {
        this.f21713f = zzheVar;
        this.f21708a = zzadVar;
        this.f21709b = j;
        this.f21710c = i;
        this.f21711d = j2;
        this.f21712e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21713f.m22310a(this.f21708a);
        this.f21713f.m22313a(this.f21709b, false);
        this.f21713f.m22308a(this.f21708a, this.f21710c, this.f21711d, true, this.f21712e);
    }
}
