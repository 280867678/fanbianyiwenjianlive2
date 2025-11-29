package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.e */
/* loaded from: classes7.dex */
final class RunnableC1634e implements Runnable {

    /* renamed from: a */
    private C1633d f1028a;

    public RunnableC1634e(C1633d dVar) {
        this.f1028a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1028a.m1681a() != null) {
            this.f1028a.m1681a().onCanceled();
        }
    }
}
