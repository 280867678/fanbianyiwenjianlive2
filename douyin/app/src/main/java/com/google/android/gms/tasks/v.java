package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class v implements Runnable {
    private final /* synthetic */ u o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(u uVar) {
        this.o0 = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        d dVar;
        d dVar2;
        obj = this.o0.f6747b;
        synchronized (obj) {
            dVar = this.o0.f6748c;
            if (dVar != null) {
                dVar2 = this.o0.f6748c;
                dVar2.a();
            }
        }
    }
}
