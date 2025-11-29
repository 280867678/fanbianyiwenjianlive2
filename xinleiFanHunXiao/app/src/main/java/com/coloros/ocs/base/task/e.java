package com.coloros.ocs.base.task;

/* loaded from: classes6.dex */
final class e implements Runnable {
    private d a;

    public e(d dVar) {
        this.a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a() != null) {
            this.a.a().onCanceled();
        }
    }
}
