package com.google.android.gms.measurement.internal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.il */
/* loaded from: classes.dex */
final class RunnableC4076il implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3944do f23269a;

    /* renamed from: b */
    private final /* synthetic */ ServiceConnectionC4075ik f23270b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4076il(ServiceConnectionC4075ik ikVar, AbstractC3944do doVar) {
        this.f23270b = ikVar;
        this.f23269a = doVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f23270b) {
            this.f23270b.f23267b = false;
            if (!this.f23270b.f23266a.m18701B()) {
                this.f23270b.f23266a.mo18276C_().m19017w().m19014a("Connected to remote service");
                this.f23270b.f23266a.m18685a(this.f23269a);
            }
        }
    }
}
