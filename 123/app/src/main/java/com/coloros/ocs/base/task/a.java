package com.coloros.ocs.base.task;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
final class a implements Runnable {
    private Callable a;
    private TaskImpl b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(TaskImpl taskImpl, Callable callable) {
        this.b = taskImpl;
        this.a = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.setResult(this.a.call());
        } catch (Exception e) {
            this.b.setException(e);
        }
    }
}
