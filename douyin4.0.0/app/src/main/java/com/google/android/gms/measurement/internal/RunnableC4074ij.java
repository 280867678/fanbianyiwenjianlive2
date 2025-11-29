package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ij */
/* loaded from: classes.dex */
final class RunnableC4074ij implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3944do f23264a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC4075ik f23265b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4074ij(ServiceConnectionC4075ik ikVar, AbstractC3944do doVar) {
        this.f23265b = ikVar;
        this.f23264a = doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23265b) {
            this.f23265b.f23267b = false;
            if (!this.f23265b.f23266a.m18701B()) {
                this.f23265b.f23266a.mo18276C_().m19016x().m19014a("Connected to service");
                this.f23265b.f23266a.m18685a(this.f23264a);
            }
        }
    }
}
