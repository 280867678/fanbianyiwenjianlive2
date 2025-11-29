package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gz */
/* loaded from: classes.dex */
public final class RunnableC4036gz implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f23140a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23141b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4036gz(C4019gi giVar, long j) {
        this.f23141b = giVar;
        this.f23140a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23141b.mo18277B_().f22864k.m18982a(this.f23140a);
        this.f23141b.mo18276C_().m19017w().m19013a("Minimum session duration set", Long.valueOf(this.f23140a));
    }
}
