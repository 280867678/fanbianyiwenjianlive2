package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.i */
/* loaded from: classes6.dex */
final class RunnableC1639i implements Runnable {

    /* renamed from: a */
    private C1638h f1037a;

    /* renamed from: b */
    private Task f1038b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1639i(C1638h hVar, Task task) {
        this.f1037a = hVar;
        this.f1038b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1037a.m1806a() != null) {
            this.f1037a.m1806a().onFailure(this.f1038b.getException());
        }
    }
}
