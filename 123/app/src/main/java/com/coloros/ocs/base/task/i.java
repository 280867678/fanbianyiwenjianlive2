package com.coloros.ocs.base.task;

/* loaded from: classes6.dex */
final class i implements Runnable {
    private h a;
    private Task b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(h hVar, Task task) {
        this.a = hVar;
        this.b = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onFailure(this.b.getException());
        }
    }
}
