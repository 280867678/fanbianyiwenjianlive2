package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ha */
/* loaded from: classes.dex */
public final class RunnableC3675ha implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21116a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21117b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3675ha(C3656gi giVar, boolean z) {
        this.f21117b = giVar;
        this.f21116a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean B = this.f21117b.f21034x.m16348B();
        boolean A = this.f21117b.f21034x.m16349A();
        this.f21117b.f21034x.m16330a(this.f21116a);
        if (A == this.f21116a) {
            this.f21117b.f21034x.mo15690D_().m16431x().m16428a("Default data collection state already set to", Boolean.valueOf(this.f21116a));
        }
        if (this.f21117b.f21034x.m16348B() == B || this.f21117b.f21034x.m16348B() != this.f21117b.f21034x.m16349A()) {
            this.f21117b.f21034x.mo15690D_().m16434u().m16427a("Default data collection is different than actual status", Boolean.valueOf(this.f21116a), Boolean.valueOf(B));
        }
        this.f21117b.m16192M();
    }
}
