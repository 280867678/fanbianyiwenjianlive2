package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eu */
/* loaded from: classes.dex */
final class RunnableC3614eu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3622fb f20886a;

    /* renamed from: b */
    private final /* synthetic */ C3589dw f20887b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3614eu(C3611er erVar, C3622fb fbVar, C3589dw dwVar) {
        this.f20886a = fbVar;
        this.f20887b = dwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f20886a.m16323f() == null) {
            this.f20887b.m16450J_().m16429a("Install Referrer Reporter is null");
            return;
        }
        C3610eq f = this.f20886a.m16323f();
        f.f20875a.m16346D();
        f.m16386a(f.f20875a.mo15686H_().getPackageName());
    }
}
