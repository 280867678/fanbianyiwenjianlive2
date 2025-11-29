package tencent.p620t7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* renamed from: tencent.t7.x */
/* loaded from: classes.dex */
public final class RunnableC5431x implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AbstractC5415h f20569a;

    /* renamed from: b */
    public final /* synthetic */ C5432y f20570b;

    public RunnableC5431x(C5432y yVar, AbstractC5415h hVar) {
        this.f20570b = yVar;
        this.f20569a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC5415h a = this.f20570b.f20572b.mo2287a(this.f20569a.mo3373h());
            if (a == null) {
                C5432y yVar = this.f20570b;
                yVar.f20573c.m3385m(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = C5417j.f20535b;
            a.mo3378c(executor, this.f20570b);
            a.mo3379b(executor, this.f20570b);
            a.mo3380a(executor, this.f20570b);
        } catch (CancellationException unused) {
            this.f20570b.f20573c.m3383o();
        } catch (C5413f e) {
            if (e.getCause() instanceof Exception) {
                this.f20570b.f20573c.m3385m((Exception) e.getCause());
                return;
            }
            this.f20570b.f20573c.m3385m(e);
        } catch (Exception e2) {
            this.f20570b.f20573c.m3385m(e2);
        }
    }
}
