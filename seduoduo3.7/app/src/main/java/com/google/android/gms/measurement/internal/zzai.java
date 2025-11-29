package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzai implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzgw f21081a;

    /* renamed from: b */
    public final /* synthetic */ zzaj f21082b;

    public zzai(zzaj zzajVar, zzgw zzgwVar) {
        this.f21082b = zzajVar;
        this.f21081a = zzgwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21081a.mo22085i();
        if (zzx.m21931a()) {
            this.f21081a.mo22087g().m22446a(this);
            return;
        }
        boolean b = this.f21082b.m22752b();
        this.f21082b.f21086d = 0L;
        if (b) {
            this.f21082b.mo22150a();
        }
    }
}
