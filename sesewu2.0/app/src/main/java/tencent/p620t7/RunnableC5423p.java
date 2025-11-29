package tencent.p620t7;

import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.p */
/* loaded from: classes.dex */
public final class RunnableC5423p implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5415h f20550a;

    /* renamed from: b */
    public final /* synthetic */ C5424q f20551b;

    public RunnableC5423p(C5424q qVar, AbstractC5415h hVar) {
        this.f20551b = qVar;
        this.f20550a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC5415h hVar = (AbstractC5415h) this.f20551b.f20553b.mo3388a(this.f20550a);
            if (hVar == null) {
                C5424q qVar = this.f20551b;
                qVar.f20554c.m3385m(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = C5417j.f20535b;
            hVar.mo3378c(executor, this.f20551b);
            hVar.mo3379b(executor, this.f20551b);
            hVar.mo3380a(executor, this.f20551b);
        } catch (C5413f e) {
            if (e.getCause() instanceof Exception) {
                this.f20551b.f20554c.m3385m((Exception) e.getCause());
            } else {
                this.f20551b.f20554c.m3385m(e);
            }
        } catch (Exception e2) {
            this.f20551b.f20554c.m3385m(e2);
        }
    }
}
