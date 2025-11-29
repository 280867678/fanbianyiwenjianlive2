package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.i */
/* loaded from: classes7.dex */
final class RunnableC1638i implements Runnable {

    /* renamed from: a */
    private C1637h f1037a;

    /* renamed from: b */
    private Task f1038b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1638i(C1637h hVar, Task task) {
        this.f1037a = hVar;
        this.f1038b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1037a.m1679a() != null) {
            this.f1037a.m1679a().onFailure(this.f1038b.getException());
        }
    }
}
