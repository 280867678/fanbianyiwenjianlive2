package com.coloros.ocs.base.task;

/* loaded from: classes6.dex */
final class g implements Runnable {
    private f a;
    private Task b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(f fVar, Task task) {
        this.a = fVar;
        this.b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.a) {
            if (this.a.a() != null) {
                this.a.a().onComplete(this.b);
            }
        }
    }
}
