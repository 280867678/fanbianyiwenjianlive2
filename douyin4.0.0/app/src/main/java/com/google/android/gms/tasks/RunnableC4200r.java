package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.r */
/* loaded from: classes.dex */
final class RunnableC4200r implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23679a;

    /* renamed from: b */
    private final /* synthetic */ C4199q f23680b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4200r(C4199q qVar, AbstractC4189k kVar) {
        this.f23680b = qVar;
        this.f23679a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4175ai aiVar;
        C4175ai aiVar2;
        C4175ai aiVar3;
        AbstractC4181c cVar;
        C4175ai aiVar4;
        C4175ai aiVar5;
        if (this.f23679a.mo18155c()) {
            aiVar5 = this.f23680b.f23678c;
            aiVar5.m18188f();
            return;
        }
        try {
            cVar = this.f23680b.f23677b;
            Object a = cVar.mo16506a(this.f23679a);
            aiVar4 = this.f23680b.f23678c;
            aiVar4.m18191a((C4175ai) a);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                aiVar2 = this.f23680b.f23678c;
                aiVar2.m18192a((Exception) e.getCause());
                return;
            }
            aiVar = this.f23680b.f23678c;
            aiVar.m18192a((Exception) e);
        } catch (Exception e2) {
            aiVar3 = this.f23680b.f23678c;
            aiVar3.m18192a(e2);
        }
    }
}
