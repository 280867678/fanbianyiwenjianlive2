package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.eu */
/* loaded from: classes.dex */
final class RunnableC3977eu implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3985fb f22912a;

    /* renamed from: b */
    private final /* synthetic */ C3952dw f22913b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3977eu(C3974er erVar, C3985fb fbVar, C3952dw dwVar) {
        this.f22912a = fbVar;
        this.f22913b = dwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f22912a.m18908f() == null) {
            this.f22913b.m19035I_().m19014a("Install Referrer Reporter is null");
            return;
        }
        C3973eq f = this.f22912a.m18908f();
        f.f22901a.m18931D();
        f.m18971a(f.f22901a.mo18272G_().getPackageName());
    }
}
