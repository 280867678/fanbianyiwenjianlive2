package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.k */
/* loaded from: classes7.dex */
final class RunnableC1640k implements Runnable {

    /* renamed from: a */
    private C1639j f1042a;

    /* renamed from: b */
    private Task f1043b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1640k(C1639j jVar, Task task) {
        this.f1042a = jVar;
        this.f1043b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1042a.m1678a() != null) {
            this.f1042a.m1678a().onSuccess(this.f1043b.getResult());
        }
    }
}
