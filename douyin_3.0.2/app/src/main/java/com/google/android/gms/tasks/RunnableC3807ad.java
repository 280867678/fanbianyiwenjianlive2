package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;

/* renamed from: com.google.android.gms.tasks.ad */
/* loaded from: classes.dex */
final class RunnableC3807ad implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ AbstractC3826k f21617a;

    /* renamed from: b */
    private final /* synthetic */ C3806ac f21618b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3807ad(C3806ac acVar, AbstractC3826k kVar) {
        this.f21618b = acVar;
        this.f21617a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC3825j jVar;
        try {
            jVar = this.f21618b.f21615b;
            AbstractC3826k a = jVar.mo13998a(this.f21617a.mo15569d());
            if (a == null) {
                this.f21618b.mo15536a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            a.mo15575a(C3828m.f21637b, (AbstractC3822g) this.f21618b);
            a.mo15576a(C3828m.f21637b, (AbstractC3821f) this.f21618b);
            a.mo15578a(C3828m.f21637b, (AbstractC3819d) this.f21618b);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.f21618b.mo15536a((Exception) e.getCause());
            } else {
                this.f21618b.mo15536a((Exception) e);
            }
        } catch (CancellationException unused) {
            this.f21618b.mo15538K_();
        } catch (Exception e2) {
            this.f21618b.mo15536a(e2);
        }
    }
}
