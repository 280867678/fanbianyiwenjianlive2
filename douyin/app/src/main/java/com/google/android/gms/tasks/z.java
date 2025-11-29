package com.google.android.gms.tasks;

/* loaded from: classes.dex */
final class z implements Runnable {
    private final /* synthetic */ k o0;
    private final /* synthetic */ y p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(y yVar, k kVar) {
        this.p0 = yVar;
        this.o0 = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        f fVar;
        f fVar2;
        obj = this.p0.f6753b;
        synchronized (obj) {
            fVar = this.p0.f6754c;
            if (fVar != null) {
                fVar2 = this.p0.f6754c;
                fVar2.a(this.o0.a());
            }
        }
    }
}
