package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.e */
/* loaded from: classes6.dex */
final class RunnableC1635e implements Runnable {

    /* renamed from: a */
    private C1634d f1028a;

    public RunnableC1635e(C1634d dVar) {
        this.f1028a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1028a.m1808a() != null) {
            this.f1028a.m1808a().onCanceled();
        }
    }
}
