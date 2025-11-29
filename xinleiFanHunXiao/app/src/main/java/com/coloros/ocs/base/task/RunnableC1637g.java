package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.g */
/* loaded from: classes6.dex */
final class RunnableC1637g implements Runnable {

    /* renamed from: a */
    private C1636f f1032a;

    /* renamed from: b */
    private Task f1033b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1637g(C1636f fVar, Task task) {
        this.f1032a = fVar;
        this.f1033b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1032a.f1029a) {
            if (this.f1032a.m1807a() != null) {
                this.f1032a.m1807a().onComplete(this.f1033b);
            }
        }
    }
}
