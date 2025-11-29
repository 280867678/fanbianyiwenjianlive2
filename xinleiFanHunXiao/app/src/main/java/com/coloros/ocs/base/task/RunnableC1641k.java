package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.k */
/* loaded from: classes6.dex */
final class RunnableC1641k implements Runnable {

    /* renamed from: a */
    private C1640j f1042a;

    /* renamed from: b */
    private Task f1043b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1641k(C1640j jVar, Task task) {
        this.f1042a = jVar;
        this.f1043b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1042a.m1805a() != null) {
            this.f1042a.m1805a().onSuccess(this.f1043b.getResult());
        }
    }
}
