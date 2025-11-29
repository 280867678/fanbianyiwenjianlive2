package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.r */
/* loaded from: classes.dex */
final class RunnableC3837r implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21653a;

    /* renamed from: b */
    private final /* synthetic */ C3836q f21654b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3837r(C3836q qVar, AbstractC3826k kVar) {
        this.f21654b = qVar;
        this.f21653a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3812ai aiVar;
        C3812ai aiVar2;
        C3812ai aiVar3;
        AbstractC3818c cVar;
        C3812ai aiVar4;
        C3812ai aiVar5;
        if (this.f21653a.mo15570c()) {
            aiVar5 = this.f21654b.f21652c;
            aiVar5.m15603f();
            return;
        }
        try {
            cVar = this.f21654b.f21651b;
            Object a = cVar.mo13921a(this.f21653a);
            aiVar4 = this.f21654b.f21652c;
            aiVar4.m15606a((C3812ai) a);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                aiVar2 = this.f21654b.f21652c;
                aiVar2.m15607a((Exception) e.getCause());
                return;
            }
            aiVar = this.f21654b.f21652c;
            aiVar.m15607a((Exception) e);
        } catch (Exception e2) {
            aiVar3 = this.f21654b.f21652c;
            aiVar3.m15607a(e2);
        }
    }
}
