package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.j */
/* loaded from: classes.dex */
public final class RunnableC4091j implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4009fz f23300a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC4010g f23301b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4091j(AbstractC4010g gVar, AbstractC4009fz fzVar) {
        this.f23301b = gVar;
        this.f23300a = fzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f23300a.mo18247z_();
        if (C4125kf.m18422a()) {
            this.f23300a.mo18275D_().m18946a(this);
            return;
        }
        boolean b = this.f23301b.m18796b();
        this.f23301b.f23064d = 0L;
        if (b) {
            this.f23301b.mo18614a();
        }
    }
}
