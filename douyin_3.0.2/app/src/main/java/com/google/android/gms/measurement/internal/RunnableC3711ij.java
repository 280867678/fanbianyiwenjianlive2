package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ij */
/* loaded from: classes.dex */
final class RunnableC3711ij implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3581do f21238a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC3712ik f21239b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3711ij(ServiceConnectionC3712ik ikVar, AbstractC3581do doVar) {
        this.f21239b = ikVar;
        this.f21238a = doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f21239b) {
            this.f21239b.f21241b = false;
            if (!this.f21239b.f21240a.m16116B()) {
                this.f21239b.f21240a.mo15690D_().m16431x().m16429a("Connected to service");
                this.f21239b.f21240a.m16100a(this.f21238a);
            }
        }
    }
}
