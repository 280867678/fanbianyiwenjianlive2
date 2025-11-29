package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.x */
/* loaded from: classes.dex */
final class RunnableC3843x implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21667a;

    /* renamed from: b */
    private final /* synthetic */ C3842w f21668b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3843x(C3842w wVar, AbstractC3826k kVar) {
        this.f21668b = wVar;
        this.f21667a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC3820e eVar;
        AbstractC3820e eVar2;
        obj = this.f21668b.f21665b;
        synchronized (obj) {
            eVar = this.f21668b.f21666c;
            if (eVar != null) {
                eVar2 = this.f21668b.f21666c;
                eVar2.mo15593a(this.f21667a);
            }
        }
    }
}
