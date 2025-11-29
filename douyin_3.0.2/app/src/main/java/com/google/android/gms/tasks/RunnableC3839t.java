package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.t */
/* loaded from: classes.dex */
final class RunnableC3839t implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21658a;

    /* renamed from: b */
    private final /* synthetic */ C3838s f21659b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3839t(C3838s sVar, AbstractC3826k kVar) {
        this.f21659b = sVar;
        this.f21658a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3812ai aiVar;
        C3812ai aiVar2;
        C3812ai aiVar3;
        AbstractC3818c cVar;
        try {
            cVar = this.f21659b.f21656b;
            AbstractC3826k kVar = (AbstractC3826k) cVar.mo13921a(this.f21658a);
            if (kVar == null) {
                this.f21659b.mo15536a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            kVar.mo15575a(C3828m.f21637b, (AbstractC3822g) this.f21659b);
            kVar.mo15576a(C3828m.f21637b, (AbstractC3821f) this.f21659b);
            kVar.mo15578a(C3828m.f21637b, (AbstractC3819d) this.f21659b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                aiVar2 = this.f21659b.f21657c;
                aiVar2.m15607a((Exception) e.getCause());
                return;
            }
            aiVar = this.f21659b.f21657c;
            aiVar.m15607a((Exception) e);
        } catch (Exception e2) {
            aiVar3 = this.f21659b.f21657c;
            aiVar3.m15607a(e2);
        }
    }
}
