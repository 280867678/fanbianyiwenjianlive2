package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.j */
/* loaded from: classes.dex */
public final class RunnableC3728j implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3646fz f21274a;

    /* renamed from: b */
    private final /* synthetic */ AbstractC3647g f21275b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3728j(AbstractC3647g gVar, AbstractC3646fz fzVar) {
        this.f21275b = gVar;
        this.f21274a = fzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f21274a.mo15693A_();
        if (C3762kf.m15837a()) {
            this.f21274a.mo15689E_().m16361a(this);
            return;
        }
        boolean b = this.f21275b.m16211b();
        this.f21275b.f21038d = 0L;
        if (b) {
            this.f21275b.mo16029a();
        }
    }
}
