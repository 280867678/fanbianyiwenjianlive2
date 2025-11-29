package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgv implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f21602a;

    /* renamed from: b */
    public final /* synthetic */ String f21603b;

    /* renamed from: c */
    public final /* synthetic */ String f21604c;

    /* renamed from: d */
    public final /* synthetic */ long f21605d;

    /* renamed from: e */
    public final /* synthetic */ zzgc f21606e;

    public zzgv(zzgc zzgcVar, String str, String str2, String str3, long j) {
        this.f21606e = zzgcVar;
        this.f21602a = str;
        this.f21603b = str2;
        this.f21604c = str3;
        this.f21605d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        String str = this.f21602a;
        if (str == null) {
            zzkpVar2 = this.f21606e.f21550a;
            zzkpVar2.m22069y().m22406C().m22245a(this.f21603b, (zzin) null);
            return;
        }
        zzin zzinVar = new zzin(this.f21604c, str, this.f21605d);
        zzkpVar = this.f21606e.f21550a;
        zzkpVar.m22069y().m22406C().m22245a(this.f21603b, zzinVar);
    }
}
