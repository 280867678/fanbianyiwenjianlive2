package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.t */
/* loaded from: classes.dex */
final class RunnableC4202t implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23684a;

    /* renamed from: b */
    private final /* synthetic */ C4201s f23685b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4202t(C4201s sVar, AbstractC4189k kVar) {
        this.f23685b = sVar;
        this.f23684a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4175ai aiVar;
        C4175ai aiVar2;
        C4175ai aiVar3;
        AbstractC4181c cVar;
        try {
            cVar = this.f23685b.f23682b;
            AbstractC4189k kVar = (AbstractC4189k) cVar.mo16506a(this.f23684a);
            if (kVar == null) {
                this.f23685b.mo18121a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            kVar.mo18160a(C4191m.f23663b, (AbstractC4185g) this.f23685b);
            kVar.mo18161a(C4191m.f23663b, (AbstractC4184f) this.f23685b);
            kVar.mo18163a(C4191m.f23663b, (AbstractC4182d) this.f23685b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                aiVar2 = this.f23685b.f23683c;
                aiVar2.m18192a((Exception) e.getCause());
                return;
            }
            aiVar = this.f23685b.f23683c;
            aiVar.m18192a((Exception) e);
        } catch (Exception e2) {
            aiVar3 = this.f23685b.f23683c;
            aiVar3.m18192a(e2);
        }
    }
}
