package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;

/* renamed from: com.google.android.gms.tasks.ad */
/* loaded from: classes.dex */
final class RunnableC4170ad implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC4189k f23643a;

    /* renamed from: b */
    private final /* synthetic */ C4169ac f23644b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4170ad(C4169ac acVar, AbstractC4189k kVar) {
        this.f23644b = acVar;
        this.f23643a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC4188j jVar;
        try {
            jVar = this.f23644b.f23641b;
            AbstractC4189k a = jVar.mo16583a(this.f23643a.mo18154d());
            if (a == null) {
                this.f23644b.mo18121a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            a.mo18160a(C4191m.f23663b, (AbstractC4185g) this.f23644b);
            a.mo18161a(C4191m.f23663b, (AbstractC4184f) this.f23644b);
            a.mo18163a(C4191m.f23663b, (AbstractC4182d) this.f23644b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.f23644b.mo18121a((Exception) e.getCause());
            } else {
                this.f23644b.mo18121a((Exception) e);
            }
        } catch (CancellationException unused) {
            this.f23644b.mo18123J_();
        } catch (Exception e2) {
            this.f23644b.mo18121a(e2);
        }
    }
}
