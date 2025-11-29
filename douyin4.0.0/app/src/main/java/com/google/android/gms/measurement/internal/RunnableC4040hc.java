package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.hc */
/* loaded from: classes.dex */
public final class RunnableC4040hc implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f23145a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23146b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4040hc(C4019gi giVar, long j) {
        this.f23146b = giVar;
        this.f23145a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23146b.mo18277B_().f22865l.m18982a(this.f23145a);
        this.f23146b.mo18276C_().m19017w().m19013a("Session timeout duration set", Long.valueOf(this.f23145a));
    }
}
