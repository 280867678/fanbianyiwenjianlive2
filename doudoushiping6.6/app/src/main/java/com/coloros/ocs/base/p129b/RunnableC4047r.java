package com.coloros.ocs.base.p129b;

/* renamed from: com.coloros.ocs.base.b.r */
/* loaded from: classes2.dex */
final class RunnableC4047r implements Runnable {

    /* renamed from: a */
    private C4046q f11772a;

    /* renamed from: b */
    private AbstractC4032g f11773b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4047r(C4046q qVar, AbstractC4032g gVar) {
        this.f11772a = qVar;
        this.f11773b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f11772a.f11769a) {
            if (this.f11772a.m57059a() != null) {
                this.f11772a.m57059a().m57112a(this.f11773b);
            }
        }
    }
}
