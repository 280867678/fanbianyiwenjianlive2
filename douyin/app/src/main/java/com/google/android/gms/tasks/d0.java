package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
final class d0 implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ c0 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d0(c0 c0Var, k kVar) {
        this.p0 = c0Var;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar;
        try {
            jVar = this.p0.f6718b;
            k a2 = jVar.a(this.o0.b());
            if (a2 == null) {
                this.p0.a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            a2.a(m.f6732b, (g) this.p0);
            a2.a(m.f6732b, (f) this.p0);
            a2.a(m.f6732b, (d) this.p0);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.p0.a((Exception) e.getCause());
            } else {
                this.p0.a((Exception) e);
            }
        } catch (CancellationException unused) {
            this.p0.a();
        } catch (Exception e2) {
            this.p0.a(e2);
        }
    }
}
