package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ht */
/* loaded from: classes.dex */
public final class RunnableC3694ht implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f21168a;

    /* renamed from: b */
    private final /* synthetic */ zzkj f21169b;

    /* renamed from: c */
    private final /* synthetic */ zzm f21170c;

    /* renamed from: d */
    private final /* synthetic */ C3692hr f21171d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3694ht(C3692hr hrVar, boolean z, zzkj zzkjVar, zzm zzmVar) {
        this.f21171d = hrVar;
        this.f21168a = z;
        this.f21169b = zzkjVar;
        this.f21170c = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3581do doVar;
        doVar = this.f21171d.f21158b;
        if (doVar == null) {
            this.f21171d.mo15690D_().m16450J_().m16429a("Discarding data. Failed to set user attribute");
            return;
        }
        this.f21171d.m16099a(doVar, this.f21168a ? null : this.f21169b, this.f21170c);
        this.f21171d.m16108J();
    }
}
