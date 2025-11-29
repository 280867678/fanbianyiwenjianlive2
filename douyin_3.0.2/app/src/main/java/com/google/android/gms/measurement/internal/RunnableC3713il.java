package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.il */
/* loaded from: classes.dex */
final class RunnableC3713il implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3581do f21243a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC3712ik f21244b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3713il(ServiceConnectionC3712ik ikVar, AbstractC3581do doVar) {
        this.f21244b = ikVar;
        this.f21243a = doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21244b) {
            this.f21244b.f21241b = false;
            if (!this.f21244b.f21240a.m16116B()) {
                this.f21244b.f21240a.mo15690D_().m16432w().m16429a("Connected to remote service");
                this.f21244b.f21240a.m16100a(this.f21243a);
            }
        }
    }
}
