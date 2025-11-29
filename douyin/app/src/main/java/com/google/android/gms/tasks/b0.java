package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class b0 implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ a0 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b0(a0 a0Var, k kVar) {
        this.p0 = a0Var;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        g gVar;
        g gVar2;
        obj = this.p0.f6714b;
        synchronized (obj) {
            gVar = this.p0.f6715c;
            if (gVar != null) {
                gVar2 = this.p0.f6715c;
                gVar2.a(this.o0.b());
            }
        }
    }
}
