package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ha */
/* loaded from: classes.dex */
public final class RunnableC4038ha implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23142a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23143b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4038ha(C4019gi giVar, boolean z) {
        this.f23143b = giVar;
        this.f23142a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean B = this.f23143b.f23060x.m18933B();
        boolean A = this.f23143b.f23060x.m18934A();
        this.f23143b.f23060x.m18915a(this.f23142a);
        if (A == this.f23142a) {
            this.f23143b.f23060x.mo18276C_().m19016x().m19013a("Default data collection state already set to", Boolean.valueOf(this.f23142a));
        }
        if (this.f23143b.f23060x.m18933B() == B || this.f23143b.f23060x.m18933B() != this.f23143b.f23060x.m18934A()) {
            this.f23143b.f23060x.mo18276C_().m19019u().m19012a("Default data collection is different than actual status", Boolean.valueOf(this.f23142a), Boolean.valueOf(B));
        }
        this.f23143b.m18777M();
    }
}
