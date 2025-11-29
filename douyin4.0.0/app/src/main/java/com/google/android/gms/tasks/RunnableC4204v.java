package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.v */
/* loaded from: classes.dex */
final class RunnableC4204v implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4203u f23689a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4204v(C4203u uVar) {
        this.f23689a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC4182d dVar;
        AbstractC4182d dVar2;
        obj = this.f23689a.f23687b;
        synchronized (obj) {
            dVar = this.f23689a.f23688c;
            if (dVar != null) {
                dVar2 = this.f23689a.f23688c;
                dVar2.mo18123J_();
            }
        }
    }
}
