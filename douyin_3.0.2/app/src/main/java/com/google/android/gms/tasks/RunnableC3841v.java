package com.google.android.gms.tasks;

/* renamed from: com.google.android.gms.tasks.v */
/* loaded from: classes.dex */
final class RunnableC3841v implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3840u f21663a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3841v(C3840u uVar) {
        this.f21663a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        AbstractC3819d dVar;
        AbstractC3819d dVar2;
        obj = this.f21663a.f21661b;
        synchronized (obj) {
            dVar = this.f21663a.f21662c;
            if (dVar != null) {
                dVar2 = this.f21663a.f21662c;
                dVar2.mo15538K_();
            }
        }
    }
}
