package com.coloros.ocs.base.task;

/* renamed from: com.coloros.ocs.base.task.g */
/* loaded from: classes7.dex */
final class RunnableC1636g implements Runnable {

    /* renamed from: a */
    private C1635f f1032a;

    /* renamed from: b */
    private Task f1033b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1636g(C1635f fVar, Task task) {
        this.f1032a = fVar;
        this.f1033b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1032a.f1029a) {
            if (this.f1032a.m1680a() != null) {
                this.f1032a.m1680a().onComplete(this.f1033b);
            }
        }
    }
}
