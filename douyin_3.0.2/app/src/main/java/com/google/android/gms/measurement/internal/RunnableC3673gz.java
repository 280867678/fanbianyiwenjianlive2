package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gz */
/* loaded from: classes.dex */
public final class RunnableC3673gz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f21114a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21115b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3673gz(C3656gi giVar, long j) {
        this.f21115b = giVar;
        this.f21114a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21115b.mo15691C_().f20838k.m16397a(this.f21114a);
        this.f21115b.mo15690D_().m16432w().m16428a("Minimum session duration set", Long.valueOf(this.f21114a));
    }
}
