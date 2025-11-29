package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class t implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ s p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(s sVar, k kVar) {
        this.p0 = sVar;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var;
        i0 i0Var2;
        i0 i0Var3;
        c cVar;
        try {
            cVar = this.p0.f6744b;
            k kVar = (k) cVar.a(this.o0);
            if (kVar == null) {
                this.p0.a((Exception) new NullPointerException("Continuation returned null"));
                return;
            }
            kVar.a(m.f6732b, (g) this.p0);
            kVar.a(m.f6732b, (f) this.p0);
            kVar.a(m.f6732b, (d) this.p0);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                i0Var2 = this.p0.f6745c;
                i0Var2.a((Exception) e.getCause());
                return;
            }
            i0Var = this.p0.f6745c;
            i0Var.a((Exception) e);
        } catch (Exception e2) {
            i0Var3 = this.p0.f6745c;
            i0Var3.a(e2);
        }
    }
}
