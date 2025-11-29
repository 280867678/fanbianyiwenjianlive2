package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class r implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ q p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(q qVar, k kVar) {
        this.p0 = qVar;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var;
        i0 i0Var2;
        i0 i0Var3;
        c cVar;
        i0 i0Var4;
        i0 i0Var5;
        if (this.o0.c()) {
            i0Var5 = this.p0.f6742c;
            i0Var5.f();
            return;
        }
        try {
            cVar = this.p0.f6741b;
            Object a2 = cVar.a(this.o0);
            i0Var4 = this.p0.f6742c;
            i0Var4.a((i0) a2);
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                i0Var2 = this.p0.f6742c;
                i0Var2.a((Exception) e.getCause());
                return;
            }
            i0Var = this.p0.f6742c;
            i0Var.a((Exception) e);
        } catch (Exception e2) {
            i0Var3 = this.p0.f6742c;
            i0Var3.a(e2);
        }
    }
}
