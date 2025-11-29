package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzit implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzin f21766a;

    /* renamed from: b */
    public final /* synthetic */ long f21767b;

    /* renamed from: c */
    public final /* synthetic */ zzim f21768c;

    public zzit(zzim zzimVar, zzin zzinVar, long j) {
        this.f21768c = zzimVar;
        this.f21766a = zzinVar;
        this.f21767b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21768c.m22247a(this.f21766a, false, this.f21767b);
        zzim zzimVar = this.f21768c;
        zzimVar.f21736e = null;
        zzimVar.m22630q().m22217a((zzin) null);
    }
}
