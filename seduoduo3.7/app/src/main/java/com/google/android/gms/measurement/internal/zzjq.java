package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjq implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzep f21854a;

    /* renamed from: b */
    public final /* synthetic */ zzjp f21855b;

    public zzjq(zzjp zzjpVar, zzep zzepVar) {
        this.f21855b = zzjpVar;
        this.f21854a = zzepVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21855b) {
            this.f21855b.f21851a = false;
            if (!this.f21855b.f21853c.m22239A()) {
                this.f21855b.f21853c.mo22086h().m22569z().m22567a("Connected to remote service");
                this.f21855b.f21853c.m22219a(this.f21854a);
            }
        }
    }
}
