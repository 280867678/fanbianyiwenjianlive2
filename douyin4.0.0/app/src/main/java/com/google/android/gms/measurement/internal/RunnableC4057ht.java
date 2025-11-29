package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ht */
/* loaded from: classes.dex */
public final class RunnableC4057ht implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ boolean f23194a;

    /* renamed from: b */
    private final /* synthetic */ zzkj f23195b;

    /* renamed from: c */
    private final /* synthetic */ zzm f23196c;

    /* renamed from: d */
    private final /* synthetic */ C4055hr f23197d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4057ht(C4055hr hrVar, boolean z, zzkj zzkjVar, zzm zzmVar) {
        this.f23197d = hrVar;
        this.f23194a = z;
        this.f23195b = zzkjVar;
        this.f23196c = zzmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3944do doVar;
        doVar = this.f23197d.f23184b;
        if (doVar == null) {
            this.f23197d.mo18276C_().m19035I_().m19014a("Discarding data. Failed to set user attribute");
            return;
        }
        this.f23197d.m18684a(doVar, this.f23194a ? null : this.f23195b, this.f23196c);
        this.f23197d.m18693J();
    }
}
