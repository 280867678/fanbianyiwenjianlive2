package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzgo implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzar f21585a;

    /* renamed from: b */
    public final /* synthetic */ String f21586b;

    /* renamed from: c */
    public final /* synthetic */ zzgc f21587c;

    public zzgo(zzgc zzgcVar, zzar zzarVar, String str) {
        this.f21587c = zzgcVar;
        this.f21585a = zzarVar;
        this.f21586b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkp zzkpVar;
        zzkp zzkpVar2;
        zzkpVar = this.f21587c.f21550a;
        zzkpVar.m22071w();
        zzkpVar2 = this.f21587c.f21550a;
        zzkpVar2.m22122a(this.f21585a, this.f21586b);
    }
}
