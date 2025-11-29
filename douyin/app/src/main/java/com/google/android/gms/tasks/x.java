package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class x implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ w p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public x(w wVar, k kVar) {
        this.p0 = wVar;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        e eVar;
        e eVar2;
        obj = this.p0.f6750b;
        synchronized (obj) {
            eVar = this.p0.f6751c;
            if (eVar != null) {
                eVar2 = this.p0.f6751c;
                eVar2.a(this.o0);
            }
        }
    }
}
