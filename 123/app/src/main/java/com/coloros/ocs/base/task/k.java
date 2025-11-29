package com.coloros.ocs.base.task;

/* loaded from: classes6.dex */
final class k implements Runnable {
    private j a;
    private Task b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(j jVar, Task task) {
        this.a = jVar;
        this.b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onSuccess(this.b.getResult());
        }
    }
}
