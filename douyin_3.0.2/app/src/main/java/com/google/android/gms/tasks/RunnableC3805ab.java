package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.ab */
/* loaded from: classes.dex */
final class RunnableC3805ab implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21612a;

    /* renamed from: b */
    private final /* synthetic */ C3804aa f21613b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3805ab(C3804aa aaVar, AbstractC3826k kVar) {
        this.f21613b = aaVar;
        this.f21612a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC3822g gVar;
        AbstractC3822g gVar2;
        obj = this.f21613b.f21610b;
        synchronized (obj) {
            gVar = this.f21613b.f21611c;
            if (gVar != null) {
                gVar2 = this.f21613b.f21611c;
                gVar2.mo15535a(this.f21612a.mo15569d());
            }
        }
    }
}
