package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hc */
/* loaded from: classes.dex */
public final class RunnableC3677hc implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f21119a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21120b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3677hc(C3656gi giVar, long j) {
        this.f21120b = giVar;
        this.f21119a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21120b.mo15691C_().f20839l.m16397a(this.f21119a);
        this.f21120b.mo15690D_().m16432w().m16428a("Session timeout duration set", Long.valueOf(this.f21119a));
    }
}
