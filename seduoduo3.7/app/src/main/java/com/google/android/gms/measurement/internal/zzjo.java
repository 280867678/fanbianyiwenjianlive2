package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjo implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzep f21849a;

    /* renamed from: b */
    public final /* synthetic */ zzjp f21850b;

    public zzjo(zzjp zzjpVar, zzep zzepVar) {
        this.f21850b = zzjpVar;
        this.f21849a = zzepVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21850b) {
            this.f21850b.f21851a = false;
            if (!this.f21850b.f21853c.m22239A()) {
                this.f21850b.f21853c.mo22086h().m22590A().m22567a("Connected to service");
                this.f21850b.f21853c.m22219a(this.f21849a);
            }
        }
    }
}
