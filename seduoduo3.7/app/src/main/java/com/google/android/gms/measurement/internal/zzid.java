package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzid implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f21715a;

    /* renamed from: b */
    public final /* synthetic */ zzhe f21716b;

    public zzid(zzhe zzheVar, boolean z) {
        this.f21716b = zzheVar;
        this.f21715a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean c = this.f21716b.f21601a.m22387c();
        boolean H = this.f21716b.f21601a.m22401H();
        this.f21716b.f21601a.m22392a(this.f21715a);
        if (H == this.f21715a) {
            this.f21716b.f21601a.mo22086h().m22590A().m22566a("Default data collection state already set to", Boolean.valueOf(this.f21715a));
        }
        if (this.f21716b.f21601a.m22387c() == c || this.f21716b.f21601a.m22387c() != this.f21716b.f21601a.m22401H()) {
            this.f21716b.f21601a.mo22086h().m22571x().m22565a("Default data collection is different than actual status", Boolean.valueOf(this.f21715a), Boolean.valueOf(c));
        }
        this.f21716b.m22314L();
    }
}
